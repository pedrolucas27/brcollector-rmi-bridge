package br.ufrn.lii;

import br.ufrn.lii.brcollector.connection.rmi.Bridge;
import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.bridge.RequestBridgeImpl;
import br.ufrn.lii.bridge.config.OpcConfig;
import br.ufrn.lii.bridge.config.utils.RDAConfigurationJsonReader;
import br.ufrn.lii.bridge.config.utils.XmlConfigurationConverter;
import br.ufrn.lii.client.RdaBridge;
import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;
import br.ufrn.lii.mock.OpcMockServer;
import org.junit.After;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class OpcBridgeTest {

    private static Map<String, RequestRDA> requestRDAS;

    @BeforeClass
    public static void setUpOpcBridge() throws Exception {
        // Inicializa a bridge
        OpcConfig opcConfig = getOpcConfig();
        new Bridge().registry(new RequestBridgeImpl(opcConfig));

        // Cria um cliente rmi
        RdaBridge bridge = new RdaBridge("localhost", 1098, "bridge");

        // Requisita os servidores configurados disponíveis
        List<String> servers = bridge.getRdaServers();

        // Carrega as conexões para cada servidor
        loadConnectionsOnServers(bridge, servers);
    }

    private static void loadConnectionsOnServers(RdaBridge rdaBridge, List<String> servers) throws RemoteException {
        requestRDAS = new HashMap<>();
        for(String serverName : servers){
            RequestRDA rda = rdaBridge.getRequest(serverName);
            rda.connect();

            requestRDAS.put(serverName, rda);
        }
    }

    private static OpcConfig getOpcConfig() throws ParserConfigurationException, IOException, SAXException {
        Path parentDirectory = Paths.get(System.getProperty("user.dir")).resolve("config");

        if(!Files.exists(parentDirectory.resolve("config.json"))){
            XmlConfigurationConverter converter = new XmlConfigurationConverter(parentDirectory);
            converter.convertToNewBrCollectorConfig("configs-service-BRCollector.xml");
        }

        RDAConfigurationJsonReader reader = new RDAConfigurationJsonReader(parentDirectory);
        OpcConfig opcConfig = reader.convertJsonToOpcConfig("config.json");
    }

    @After
    public void tearDownOpcBridge() throws RemoteException {
        for(String server : requestRDAS.keySet()){
            requestRDAS.get(server).disconnect();
        }
        requestRDAS = new HashMap<>();
    }

    @Test
    public void shouldListRootNodesOnAllServers() throws RemoteException {
        TagItem node = new TagItem();
        node.setIdStr("");

        for(RequestRDA rda : requestRDAS.values()){
            List<TagItem> rootNodes = rda.browseNode(node);
            Assertions.assertFalse(rootNodes.isEmpty(), "No empty.");
        }
    }

    @Test
    public void shouldThrowExceptionForInvalidNodeID() {
        TagItem node = new TagItem();
        node.setIdStr(null);

        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.browseNode(node), "Test exception list node with null ID.");
        }
    }

    @Test
    public void shouldThrowExceptionForNullNode() {
        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.browseNode(null), "Test exception list null node.");
        }
    }

    @Test
    public void shouldCreateValidGroups() throws RemoteException {
        for(String key : requestRDAS.keySet()){
            String groupName = key.concat("-group");
            TagItemGroup itemGroup = requestRDAS.get(key).createGroup(groupName);
            Assertions.assertEquals(itemGroup.getGroupName(), groupName);
        }
    }

    @Test
    public void shouldThrowExceptionForInvalidGroupName() {
        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.createGroup(null), "Test exception from creating group with null name.");
        }
    }

    @Test
    public void shouldRemoveValidGroups() throws RemoteException {
        List<TagItemGroup> groups = new ArrayList<>();

        for(String key : requestRDAS.keySet()){
            TagItemGroup group = requestRDAS.get(key).createGroup(key);
            groups.add(group);
        }

        for(TagItemGroup group : groups){
            boolean result = requestRDAS.get(group.getGroupName()).removeGroup(group);
            Assertions.assertTrue(result, "remove valid group.");
        }
    }

    @Test
    public void shouldThrowExceptionForNonExistentGroup() {
        TagItemGroup fakeGroup = new TagItemGroup("non-existent-group");
        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.removeGroup(fakeGroup), "Removing a group that does not exist.");
        }
    }

    @Test
    public void shouldThrowExceptionForGroupWithInvalidName() {
        TagItemGroup fakeGroup = new TagItemGroup(null);
        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(NullPointerException.class, () -> rda.removeGroup(fakeGroup), "Group name is null.");
        }
    }

    @Test
    public void  shouldReadValidItemValues() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            String itemId = OpcMockServer.getItemIdReadable(rda.getServerName());

            TagItem tag = new TagItem();
            tag.setIdStr(itemId);

            ProcessData processData = rda.getCurrentValue(tag);
            Assertions.assertNotNull(processData.getValue());
        }
    }

    @Test
    public void  shouldThrowExceptionForNullItemID() {
        for(RequestRDA rda : requestRDAS.values()){
            TagItem tag = new TagItem();
            tag.setIdStr(null);
            Assertions.assertThrows(NullPointerException.class, () -> rda.getCurrentValue(tag), "Test exception null tag Id.");
        }
    }

    @Test
    public void  shouldThrowExceptionForNullItem() {
        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.getCurrentValue(null), "Test exception read null tag.");
        }
    }

    @Test
    public void shouldWriteValidItemValues() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            int value = (int) (Math.random() * 1000);

            String itemId = OpcMockServer.getItemIdWriting(rda.getServerName());
            TagItem tag = new TagItem();
            tag.setIdStr(itemId);

            boolean result = rda.writeValue(tag, new GenericData(value));
            Assertions.assertTrue(result, "writing valid value");
        }
    }

    @Test
    public void shouldThrowExceptionForWriteNullTag() {
        for(RequestRDA rda : requestRDAS.values()){
            int value = (int) (Math.random() * 1000);
            Assertions.assertThrows(NullPointerException.class, () -> rda.writeValue(null, new GenericData(value)), "Test exception write null Tag");
        }
    }

    @Test
    public void shouldThrowExceptionForWriteNullValue() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            String itemId = OpcMockServer.getItemIdWriting(rda.getServerName());

            TagItem tag = new TagItem();
            tag.setIdStr(itemId);

            Assertions.assertThrows(NullPointerException.class, () -> rda.writeValue(tag, null), "Test exception write invalid value");
        }
    }

    @Test
    public void shouldGetTagDetails() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            String itemId = OpcMockServer.getItemIdReadable(rda.getServerName());
            TagItem tag = new TagItem();
            tag.setIdStr(itemId);

            TagInfo expected = OpcMockServer.getTagInfo(rda.getServerName());
            TagInfo actual = rda.getTagInfo(tag);

            Assertions.assertEquals(expected, actual);
        }
    }

    @Test
    public void shouldThrowExceptionForNullTagDetail() {
        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.getTagInfo(null), "Test exception null tag detail.");
        }
    }

    @Test
    public void shouldThrowExceptionForTagDetailWithNullID() {
        for(RequestRDA rda : requestRDAS.values()){
            TagItem tag = new TagItem();
            tag.setIdStr(null);
            Assertions.assertThrows(NullPointerException.class, () -> rda.getTagInfo(tag), "Test exception tag detail with null id.");
        }
    }

    @Test
    public void shouldThrowExceptionForInvalidTagDetail(){
        TagItem fakeTag = new TagItem();
        fakeTag.setIdStr("fake-tag");

        for(RequestRDA rda : requestRDAS.values()){
            Assertions.assertThrows(RemoteException.class, () -> rda.getTagInfo(fakeTag), "Test exception invalid tag detail.");
        }
    }

    @Test
    public void shouldAddValidItemsToGroups() throws RemoteException, InterruptedException {
        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItemGroup group = rda.createGroup(name);

            List<String> ids = OpcMockServer.getItemIdsReadable(name);
            TagItem[] tgs = ids.stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);

            List<Boolean> bools =  rda.addItemsToGroup(group, tgs);
            Assertions.assertEquals(ids.size(), bools.stream().filter(b -> b).count());
        }
    }

    @Test
    public void shouldThrowExceptionForInvalidItemsInGroups() throws RemoteException, InterruptedException {
        TagItem tag0 = new TagItem();
        tag0.setIdStr("fake-0");

        TagItem tag1 = new TagItem();
        tag1.setIdStr("fake-1");

        for(RequestRDA rda : requestRDAS.values()){
            TagItemGroup group = rda.createGroup(rda.getServerName());
            List<Boolean> bools =  rda.addItemsToGroup(group, tag0, tag1);
            Assertions.assertNotEquals(2, bools.stream().filter(b -> b).count());
        }
    }

    @Test
    public void shouldThrowExceptionForEmptyItemListInGroups() throws RemoteException, InterruptedException {
        for(RequestRDA rda : requestRDAS.values()){
            TagItemGroup group = rda.createGroup(rda.getServerName());
            List<Boolean> bools =  rda.addItemsToGroup(group);
            Assertions.assertNotEquals(2, bools.stream().filter(b -> b).count());
        }
    }

    @Test
    public void shouldThrowExceptionForAddingItemsToInvalidGroup() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItem[] tgs = OpcMockServer.getItemIdsReadable(name).stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);

            Assertions.assertThrows(NullPointerException.class, () -> rda.addItemsToGroup(new TagItemGroup(null), tgs), "Test exception of adding items to null group.");
        }
    }

    @Test
    public void shouldThrowExceptionWhenRemovingValidItemsFromInvalidGroup() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItem[] tgs = OpcMockServer.getItemIdsReadable(name).stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);

            Assertions.assertThrows(NullPointerException.class, () -> rda.removeItemsFromGroup(new TagItemGroup(null), tgs));
        }
    }

    @Test
    public void shouldRemoveValidItemsFromGroups() throws RemoteException, InterruptedException {
        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItemGroup group = rda.createGroup(name);
            TagItem[] tgs = OpcMockServer.getItemIdsReadable(name).stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);

            List<Boolean> addResult = rda.addItemsToGroup(group, tgs);
            List<Boolean> removeResult = rda.removeItemsFromGroup(group, tgs);

            Assertions.assertEquals(addResult.size(), removeResult.stream().filter(b -> b).count());
        }
    }

    @Test
    public void shouldThrowExceptionForRemovingInvalidItemsFromGroups() throws RemoteException, InterruptedException {
        TagItem invalidItem = new TagItem();
        invalidItem.setIdStr("invalid-item");

        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItemGroup group = rda.createGroup(name);
            TagItem[] tgs = OpcMockServer.getItemIdsReadable(name).stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);

            List<Boolean> addResult = rda.addItemsToGroup(group, tgs);
            List<Boolean> removeResult = rda.removeItemsFromGroup(group, invalidItem);

            Assertions.assertNotEquals(addResult.size(), removeResult.stream().filter(b -> b).count());
        }
    }

    @Test
    public void shouldRemoveItemsWithNullIDFromGroups() throws RemoteException, InterruptedException {
        TagItem invalidItem = new TagItem();
        invalidItem.setIdStr(null);

        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItemGroup group = rda.createGroup(name);
            TagItem[] tgs = OpcMockServer.getItemIdsReadable(name).stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);

            rda.addItemsToGroup(group, tgs);
            List<Boolean> removeResult = rda.removeItemsFromGroup(group, invalidItem);

            Assertions.assertEquals(0, removeResult.stream().filter(b -> b).count());
        }
    }


    @Test
    public void shouldRemoveAllItemsFromGroups() throws RemoteException, InterruptedException {
        for(RequestRDA rda : requestRDAS.values()){
            String name = rda.getServerName();

            TagItemGroup group = rda.createGroup(name);
            TagItem[] tgs = OpcMockServer.getItemIdsReadable(name).stream().map(OpcMockServer::mockTag).toArray(TagItem[]::new);
            rda.addItemsToGroup(group, tgs);

            List<Boolean> removeResult = rda.removeItemsFromGroup(group);

            Assertions.assertEquals(1, removeResult.stream().filter(b -> b).count());
        }
    }

    @Test
    public void shouldReturnEmptyDetailList() throws RemoteException {
        for(RequestRDA rda : requestRDAS.values()){
            Map<String, TagInfo> infos = rda.getTagInfos();
            Assertions.assertTrue(infos.keySet().isEmpty());
        }
    }
}
