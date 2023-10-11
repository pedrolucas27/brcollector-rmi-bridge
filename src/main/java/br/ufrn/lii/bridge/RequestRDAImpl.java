package br.ufrn.lii.bridge;

import br.ufrn.lii.grpc.RDAGrpc;
import br.ufrn.lii.grpc.RDAGrpc.RDABlockingStub;
import br.ufrn.lii.grpc.RDAGrpc.RDAStub;
import br.ufrn.lii.grpc.Rda.*;
import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.ProcessVariableSubscription;
import br.ufrn.lii.commonsdomain.Quality;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;
import br.ufrn.lii.commonsdomain.process.realtime.RealtimeProcessCallback;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;
import io.grpc.stub.StreamObserver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.*;
import java.util.stream.Collectors;

public class RequestRDAImpl extends UnicastRemoteObject implements RequestRDA {

    private String host;
    private String server;
    private ManagedChannel managedChannel;
    private Connection connection;
    private RDABlockingStub rdaBlockingStub;
    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    protected RequestRDAImpl(String host, String server) throws RemoteException {
        super();
        this.host = host;
        this.server = server;
        setup();
    }

    private void setup() {
        this.managedChannel = ManagedChannelBuilder
                .forAddress("10.7.155.161", 5050)
                .usePlaintext()
                .build();
    }

    @Override
    public boolean connect() throws RemoteException {
        logger.info("Preparando conexão no servidor = {}", this.server);
        this.rdaBlockingStub = RDAGrpc.newBlockingStub(this.managedChannel);

        RequestServer requestServer = RequestServer.newBuilder()
                .setHostname(this.host)
                .setServer(this.server)
                .build();
        this.connection = this.rdaBlockingStub.connect(requestServer);

        boolean connectionEstablished = Objects.nonNull(this.connection);
        if (connectionEstablished) {
            logger.info("Conexão realizada.");
        } else {
            logger.debug("Falha ao tentar estabelecer conexão.");
        }

        return connectionEstablished;
    }

    @Override
    public boolean disconnect() throws RemoteException {
        logger.info("Fechando a conexão com o servidor = {}", this.server);
        validateGrpcConnection();

        RequestConnection requestConnection = RequestConnection.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .build();
        Bool result = this.rdaBlockingStub.disconnect(requestConnection);

        return result.getResult();
    }

    @Override
    public boolean isConnected() throws RemoteException {
        logger.info("Checando conexão...");
        validateGrpcConnection();

        RequestConnection requestConnection = RequestConnection.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .build();

        return this.rdaBlockingStub.isConnected(requestConnection).getResult();
    }

    @Override
    public String getServerName() throws RemoteException {
        return this.server;
    }

    @Override
    public boolean supportsHierarchialListing() throws RemoteException {
        throw new UnsupportedOperationException("Método não suportado.");
    }

    @Override
    public List<TagItem> searchTagItems(String mask) throws RemoteException {
        throw new UnsupportedOperationException("Método não suportado.");
    }

    @Override
    public List<TagItem> browseNode(TagItem node) throws RemoteException {
        logger.info("Listando nó's do nodo = {} ", node);
        isConnected();

        String strNode = Objects.isNull(node) ? "" : node.getIdStr();
        try {
            RequestNode requestNode = RequestNode.newBuilder()
                    .setConnectionId(this.connection.getConnectionId())
                    .setNode(strNode)
                    .build();
            Nodes nodes = this.rdaBlockingStub.browseNode(requestNode);

            return nodes.getNodeList().stream()
                    .map(this::toTagItem)
                    .collect(Collectors.toList());
        }catch (Exception exception){
            logger.error("Erro na busca por nó's ou o nó não possui filhos.");
        }

        return new ArrayList<>();
    }

    @Override
    public TagInfo getTagInfo(TagItem tagItem) throws RemoteException {
        logger.info("Buscando informações do item tag = {}.", tagItem);
        isConnected();

        RequestItemId requestItemId = RequestItemId.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .setItemId(tagItem.getIdStr())
                .build();
        ItemProperties itemProperties = this.rdaBlockingStub.getItemProperties(requestItemId);

        TagInfo tagInfo = new TagInfo(itemProperties.getItemId());
        tagInfo.setDescription(itemProperties.getDescription());
        tagInfo.setType(itemProperties.getType().name());
        tagInfo.setRangeMin(String.valueOf(itemProperties.getLowRange()));
        tagInfo.setRangeMax(String.valueOf(itemProperties.getHighRange()));
        tagInfo.setEngUnit(itemProperties.getEngUnit());

        return tagInfo;
    }

    @Override
    public Map<String, TagInfo> getTagInfos(TagItem... tagItem) throws RemoteException {
        logger.info("Detalhando tags ...");
        Map<String, TagInfo> tagInfos = new HashMap<>();
        for (TagItem element : tagItem) {
            tagInfos.put(element.getIdStr(), this.getTagInfo(element));
        }
        return tagInfos;
    }

    @Override
    public ProcessVariableSubscription createSubscription(String name, boolean active, int updateRate, float deadBand, final RealtimeProcessCallback callback) throws RemoteException {
        logger.info("Preparando para realizar leitura assíncrona ...");
        isConnected();

        RequestGroup requestGroup = RequestGroup.newBuilder()
                .setGroupName(name)
                .setConnectionId(this.connection.getConnectionId())
                .setPercentDeadband(deadBand)
                .setUpdateRate(updateRate)
                .build();
        Group group = this.rdaBlockingStub.createGroup(requestGroup);

        startStream(callback, group.getGroupName());

        return new ProcessVariableSubscription(name, active, deadBand, updateRate);
    }

    private void startStream(RealtimeProcessCallback callback, String groupName) {
        RequestGroupName requestGroupName = RequestGroupName.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .setGroupName(groupName)
                .build();

        try {
            RDAStub stub = RDAGrpc.newStub(this.managedChannel);
            stub.startStream(requestGroupName, new StreamObserver<SingleValue>() {
                @Override
                public void onNext(SingleValue singleValue) {
                    logger.debug("Preparando envio de dado para o cliente: {} ", singleValue);
                    try {
                        callback.onDataChange(toHashMapItem(singleValue));
                    } catch (RemoteException e) {
                        logger.error("Erro no envio do dado:" + e.getCause());
                    }
                }

                @Override
                public void onError(Throwable throwable) { logger.error("Erro no fluxo gRPC: " + throwable.getCause()); }

                @Override
                public void onCompleted() { logger.info("Leitura assíncrona encerrada."); }
            });
        } catch (Exception ex) {
            logger.error("Erro na leitura assíncrona, motivo = " + ex.getCause());
        }
    }


    @Override
    public boolean isSubscriptionActive(ProcessVariableSubscription subscription) throws RemoteException {
        return subscription.isActive();
    }

    @Override
    public boolean removeSubscription(ProcessVariableSubscription subscription) throws RemoteException {
        logger.info("Removendo subscrição...");
        isConnected();
        return this.removeGroup(new TagItemGroup(subscription.getName()));
    }

    @Override
    public List<Boolean> addItemsToSubscription(ProcessVariableSubscription subscription, TagItem... tagItem) throws RemoteException {
        logger.info("Adicionado itens na subscrição...");
        isConnected();
        return this.addItemsToGroup(new TagItemGroup(subscription.getName()), tagItem);
    }

    @Override
    public List<Boolean> removeItemsFromSubscription(ProcessVariableSubscription subscription, TagItem... tagItem) throws RemoteException {
        logger.info("Removendo itens da subscrição...");
        isConnected();
        return this.removeItemsFromGroup(new TagItemGroup(subscription.getName(), Arrays.asList(tagItem)), tagItem);
    }

    @Override
    public TagItemGroup createGroup(String groupName) throws RemoteException {
        logger.info("Criando grupo...");
        isConnected();

        RequestGroup requestGroup = RequestGroup.newBuilder()
                .setGroupName(groupName)
                .setConnectionId(this.connection.getConnectionId())
                .build();
        Group group = this.rdaBlockingStub.createGroup(requestGroup);

        logger.debug("Grupo criado -> {}", group);

        return new TagItemGroup(group.getGroupName());
    }

    @Override
    public boolean removeGroup(TagItemGroup group) throws RemoteException {
        logger.info("Removendo grupo...");
        isConnected();

        RequestGroupName requestGroupName = RequestGroupName.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .setGroupName(group.getGroupName())
                .build();

        return this.rdaBlockingStub.removeGroup(requestGroupName).getResult();
    }

    @Override
    public List<Boolean> addItemsToGroup(TagItemGroup group, TagItem... tagItem) throws RemoteException {
        logger.info("Adicionando itens ao grupo = {} ...", group);
        isConnected();

        RequestItem requestItem = RequestItem.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .setGroupName(group.getGroupName())
                .addAllItemId(Arrays.stream(tagItem).map(TagItem::getIdStr).collect(Collectors.toList()))
                .build();
        ItemResponse itemResponse = this.rdaBlockingStub.addItems(requestItem);

        return itemResponse.getResultList()
                .stream()
                .map(single -> !single.getError())
                .collect(Collectors.toList());
    }

    @Override
    public List<Boolean> removeItemsFromGroup(TagItemGroup group, TagItem... tagItem) throws RemoteException {
        logger.info("Removendo itens do grupo = {} ...", group);
        isConnected();

        if(Objects.nonNull(tagItem) && tagItem.length == 0){
            logger.info("Não foram informados itens a serem removidos ...");
            boolean result = this.removeGroup(group);
            return Collections.singletonList(result);
        }

        RequestItem requestItem = RequestItem.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .setGroupName(group.getGroupName())
                .addAllItemId(Arrays.stream(tagItem).map(TagItem::getIdStr).collect(Collectors.toList()))
                .build();

        ItemResponse itemResponse = this.rdaBlockingStub.removeItems(requestItem);
        return itemResponse.getResultList()
                .stream()
                .map(single -> !single.getError())
                .collect(Collectors.toList());
    }

    @Override
    public ProcessData getCurrentValue(TagItem item) throws RemoteException {
        logger.info("Lendo tag = {} ...", item);
        isConnected();

        RequestItemId requestItemId = RequestItemId.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .setItemId(item.getIdStr())
                .build();
        SingleValue singleValue = this.rdaBlockingStub.readCurrentValue(requestItemId);

        return this.toProcessData(singleValue);
    }

    @Override
    public Map<TagItem, ProcessData> getCurrentValues(TagItemGroup tagGroup) throws RemoteException {
        logger.info("Lendo grupo = {} ...", tagGroup);
        isConnected();

        RequestGroupName requestGroupName = RequestGroupName.newBuilder()
                .setGroupName(tagGroup.getGroupName())
                .setConnectionId(this.connection.getConnectionId())
                .build();
        Values values = this.rdaBlockingStub.readCurrentValues(requestGroupName);

        return this.toMapProcessData(values);
    }

    @Override
    public boolean writeValue(TagItem item, GenericData data) throws RemoteException {
        Map<TagItem, GenericData> tagItemToWrite = Collections.singletonMap(item, data);
        List<Boolean> results = this.writeValues(tagItemToWrite);
        if(Objects.nonNull(results) && !results.isEmpty()){
            return results.get(0);
        }
        return Boolean.FALSE;
    }

    @Override
    public List<Boolean> writeValues(Map<TagItem, GenericData> tagItemsToWrite) throws RemoteException {
        isConnected();
        logger.info("Escrevendo no(s) tag(s) ...");

        List<WriteValue> writeValues = getWriteValues(tagItemsToWrite);

        RequestWrite requestWrite = RequestWrite.newBuilder()
                .setConnectionId(this.connection.getConnectionId())
                .addAllValues(writeValues)
                .build();

        Bools bools = this.rdaBlockingStub.writeValues(requestWrite);
        return new ArrayList<>(bools.getResultList());
    }

    private List<WriteValue> getWriteValues(Map<TagItem, GenericData> tagItemsToWrite) {
        List<WriteValue> writeValues = new ArrayList<>();
        for (TagItem tagItem : tagItemsToWrite.keySet()) {
            WriteValue writeValue = WriteValue.newBuilder()
                    .setItemId(tagItem.getIdStr())
                    .setValue(tagItemsToWrite.get(tagItem).getStringValue())
                    .build();
            writeValues.add(writeValue);
        }
        return writeValues;
    }

    private void validateGrpcConnection() throws RemoteException {
        if (Objects.isNull(this.connection)) {
            throw new RemoteException("Conexão nula.");
        }
    }

    private TagItem toTagItem(Node node) {
        TagItem tagItem = new TagItem();
        tagItem.setName(node.getItem());
        tagItem.setIdStr(node.getFullName());
        tagItem.setHasChildren(!node.getIsLeaf());
        return tagItem;
    }

    private ProcessData toProcessData(SingleValue singleValue) {
        Data data = singleValue.getValue();

        Quality quality;
        switch (data.getQuality()){
            case GOOD:
                quality =  new Quality((short) 0xC0);
                break;
            case BAD:
                quality = new Quality((short) 0x00);
                break;
            default:
                quality = new Quality((short) 0x40);
        };

        return new ProcessData(new Date(), new GenericData(data.getValue()), quality);
    }

    private TagItem createTag(SingleValue singleValue) {
        TagItem tagItem = new TagItem();
        tagItem.setIdStr(singleValue.getItemId());
        tagItem.setName(singleValue.getItemId());
        return tagItem;
    }

    private Map<TagItem, ProcessData> toMapProcessData(Values values) {
        Map<TagItem, ProcessData> processDataMap = new HashMap<>();
        values.getValueList().forEach(singleValue -> {
            TagItem tagItem = createTag(singleValue);
            processDataMap.put(tagItem, this.toProcessData(singleValue));
        });
        return processDataMap;
    }

    private HashMap<TagItem, ProcessData> toHashMapItem(SingleValue singleValue) {
        TagItem tagItem = createTag(singleValue);
        HashMap<TagItem, ProcessData> hashMap = new HashMap<>();
        hashMap.put(tagItem, this.toProcessData(singleValue));
        return hashMap;
    }


}
