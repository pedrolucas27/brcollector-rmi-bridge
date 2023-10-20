package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;
import java.util.List;

public class BrowseNode {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("graybox");
            rda.connect();

            TagItem parentNode = new TagItem();
            parentNode.setIdStr("");

            List<TagItem> tags = rda.browseNode(parentNode);
            showResult(tags);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }

    private static void showResult(List<TagItem> tags) {
        if(tags.isEmpty()){
            System.out.println("Este 'nó' não possui filhos.");
        }else{
            tags.forEach(System.out::println);
        }
    }
}
