package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;
import java.util.List;

public class AddItemsToGroup {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItemGroup group = rda.createGroup("meu-grupo");

            TagItem tag01 = new TagItem();
            tag01.setIdStr("Random.Int4");

            TagItem tag02 = new TagItem();
            tag02.setIdStr("Random.Real4");

            List<Boolean> success = rda.addItemsToGroup(group, tag01, tag02);

            showResult(success);
        }catch (RemoteException | InterruptedException exception){
            System.err.println(exception.getMessage());
        } finally {
            if(rda != null) rda.disconnect();
        }
    }

    private static void showResult(List<Boolean> success) throws RemoteException {
        boolean hasError = success.contains(Boolean.FALSE);
        if(hasError){
            System.out.println("Houve um erro ao adicionar um dos itens ao grupo.");
        }else{
            System.out.println("Todos os itens foram adicionados ao grupo.");
        }
    }
}
