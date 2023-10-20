package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.TagManager;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;
import java.util.List;

public class RemoveItemsFromGroup {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try {
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            System.out.println("Criando grupo e adicionando item...");

            TagItem tagItem = TagManager.createTagItem("Random.Money", "Money");
            TagItemGroup group = rda.createGroup("grupo-01");
            rda.addItemsToGroup(group, tagItem);

            System.out.println("\nRemovendo item...\n");

            List<Boolean> results = rda.removeItemsFromGroup(group, tagItem);
            System.out.println("Resultado da remoção = " + results);
        } catch (RemoteException | InterruptedException exception) {
            System.err.println("Erro de comunicação remota: " + exception.getMessage());
        } finally {
            if(rda != null) rda.disconnect();
        }
    }
}
