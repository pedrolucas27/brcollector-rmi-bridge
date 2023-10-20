package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.TagItemGroup;

import java.rmi.RemoteException;

public class RemoveGroup {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            System.out.println("Criando grupo...");
            TagItemGroup group = rda.createGroup("grupo-01");

            System.out.println("\nRemovendo grupo...");
            boolean result = rda.removeGroup(group);
            if(result){
                System.out.println("Grupo removido.");
            }else{
                System.out.println("Erro ao tentar remover grupo.");
            }
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }
}
