package br.ufrn.lii.brcollector.connection.rmi;

import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.ProcessVariableSubscription;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;
import br.ufrn.lii.commonsdomain.process.realtime.RealtimeProcessCallback;

import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

public interface RequestRDA extends Connection {

    /**
     * Verifica se um determinado servidor suporta listagem de itens hierárquica.
     *
     * @return true caso o servidor suporte e false caso contrário
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    boolean supportsHierarchialListing() throws RemoteException;

    /**
     * Buca por tags que satisfaçam a máscara (expressão regular).
     *
     * @param mask Expressão regular para a busca de itens
     * @return Litsa de itens que satisfazem a máscara
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<TagItem> searchTagItems(String mask) throws RemoteException;

    /**
     * Realiza a listagem dos iténs filhos de um nó especificado pelo parâmetro node.
     *
     * @param node Nó da árvore que se deseja expandir, ou seja, listar seus filhos. Quando esse parâmetro é passado como null os filhos do nó raiz serão
     * listados
     * @return Lista de itens filhos do nó especificado
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<TagItem> browseNode(TagItem node) throws RemoteException;

    /**
     * Método auxiliar que retorna informações adicionais sobre um determinado item.
     *
     * @param tagItem Item que se deseja receber informações auxiliares
     * @return Instancia da classe TagInfo contendo informações adicionais ao TagItem
     * @throws RemoteException Em caso de falha na execução do método.
     */
    TagInfo getTagInfo(TagItem tagItem) throws RemoteException;

    /**
     * Método auxiliar que retorna informações adicionais sobre determinados itens.
     *
     * @param tagItem Itens que se deseja receber informações auxiliares
     * @return Um Hashmap contendo informações adicionais aos TagItems, as chaves
     * indicam o identificador da tag e o valor uma instancia de TagInfo que contem
     * informações da tag.
     * @throws RemoteException Em caso de falha na execução do método.
     */
    Map<String, TagInfo> getTagInfos(TagItem... tagItem) throws RemoteException;

    /**
     * Cria uma assinatura com o BR-Collector para receber dados de variáveis de processo.
     *
     * @param name Nome identificador da assinatura
     * @param active Estado da assinatura. true para criá-la ativa e false para criá-la inativa
     * @param updateRate A mais rápida taxa que o cliente será notificado. O valor de 0 significa que o cliente deseja ser notificado o mais rápido possível
     * @param deadBand O valor percentual (0 a 1) de mudança de um item que implica em uma notificação ao cliente
     * @param callback Implementação da interface RealtimeProcessCallback por onde o cliente será notificado dos valores dos itens
     * @return Instancia da classe ProcessVariableSubscription ou null em caso de falha
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    ProcessVariableSubscription createSubscription(String name, boolean active, int updateRate, float deadBand, RealtimeProcessCallback callback) throws RemoteException;

    /**
     * Informa se uma determinada subscripition está ativa no servidor.
     *
     * @param subscription Identificador da assinatura
     * @return true caso a assinatura se encontre ativa no servidor em questão
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    boolean isSubscriptionActive(ProcessVariableSubscription subscription) throws RemoteException;

    /**
     * Remove uma determinada assinatura.
     *
     * @param subscription Assinatura que se deseja remover
     * @return true caso a operação tenha sido realizada com sucesso e false caso contrário
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    boolean removeSubscription(ProcessVariableSubscription subscription) throws RemoteException;

    /**
     * Adiciona itens a serem monitorados a uma determinada assinatura.
     *
     * @param subscription Instancia da classe subscription retornada pelo método createSubscriptionRDA()
     * @param tagItem Um ou mais itens a serem adicionados
     * @return Uma lista de instâncias da classe Boolean representando se a operação de cada item obteve sucesso ou falha. Cada booleano está associado a um
     * item na mesma ordem em que for passado para a função
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<Boolean> addItemsToSubscription(ProcessVariableSubscription subscription, TagItem... tagItem) throws RemoteException;

    /**
     * Remove um ou mais itens de uma determinada assinatura.
     *
     * @param subscription Intancia da classe subscription que se deseja remover os itens.
     * @param tagItem Um ou mais itens a serem removidos
     * @return Uma lista de instâncias da classe Boolean representando se a operação de cada item obteve sucesso ou falha. Cada booleano está associado a um
     * item na mesma ordem em que for passado para a função
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<Boolean> removeItemsFromSubscription(ProcessVariableSubscription subscription, TagItem... tagItem) throws RemoteException;

    /**
     * Cria um grupo para leitura síncrona.
     *
     * @param groupName Nome para o grupo
     * @return Uma instância de <b>TagItemGroup</b> ou null em caso de falha
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    TagItemGroup createGroup(String groupName) throws RemoteException;

    /**
     * Remove um determinado grupo.
     *
     * @param group Grupo a ser removido
     * @return true caso a operação tenha sido realizada com sucesso e false caso contrário
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    boolean removeGroup(TagItemGroup group) throws RemoteException;

    /**
     * Adiciona um ou mais itens a um grupo.
     *
     * @param group Grupo onde se deseja adicionar os itens
     * @param tagItem Um ou mais itens a serem adicionados
     * @return Uma lista de instâncias da classe Boolean representando se a operação de cada item obteve sucesso ou falha. Cada booleano está associado a um
     * item na mesma ordem em que for passado para a função
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<Boolean> addItemsToGroup(TagItemGroup group, TagItem... tagItem) throws RemoteException, InterruptedException;

    /**
     * Remove um ou mais itens de um grupo.
     *
     * @param group Grupo onde se deseja remover os itens
     * @param tagItem Um ou mais itens a serem removidos
     * @return Uma lista de instâncias da classe Boolean representando se a operação de cada item obteve sucesso ou falha. Cada booleano está associado a um
     * item na mesma ordem em que for passado para a função
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    List<Boolean> removeItemsFromGroup(TagItemGroup group, TagItem... tagItem) throws RemoteException;

    /**
     * Realiza a leitura do valor atual de um ítem.
     *
     * @param item ítem a ser lido
     * @return o <code>ProcessData</code> contendo o valor do ítem.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    ProcessData getCurrentValue(TagItem item) throws RemoteException;

    /**
     * Realiza a leitura dos valores atuais dos itens pertencente ao grupo especificado.
     *
     * @param tagGroup Grupo de itens a serem lidos
     * @return Um HashMap contendo o valor de cada item pertencente ao grupo
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    Map<TagItem, ProcessData> getCurrentValues(TagItemGroup tagGroup) throws RemoteException;

    /**
     * Escreve um determinado valor em um item. A escrita de valores está condicionada a permissão de escrita do item. É possível checar se um determinado item
     * tem permissão de escrita através do método isCanWrite() da classe TagItem.
     *
     * @param item variável que se deseja inserir valor
     * @param data valor que será adicionado
     * @return <code>true</code> caso o valor tenha sido escrito com sucesso
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    boolean writeValue(TagItem item, GenericData data) throws RemoteException;

    /**
     * Escreve um determinado valor em um item. A escrita de valores está condicionada a permissão de escrita do item. É possível checar se um determinado item
     * tem permissão de escrita através do método isCanWrite() da classe TagItem.
     *
     * @param tagItemsToWrite HashMap contendo a identificação do tag e o valor a ser escrito
     * @return Uma lista de instâncias da classe Boolean representando se a operação de cada item obteve sucesso ou falha. Cada booleano está associado a um
     * item na mesma ordem em que for passado para a função
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<Boolean> writeValues(Map<TagItem, GenericData> tagItemsToWrite) throws RemoteException;
}