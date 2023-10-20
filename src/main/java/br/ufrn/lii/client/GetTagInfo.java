package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.Output;
import br.ufrn.lii.client.utils.TagManager;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;

import java.rmi.RemoteException;

public class GetTagInfo {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItem tag = TagManager.createTagItem("Random.Int4","Random.Int4");

            TagInfo tagInfo = rda.getTagInfo(tag);
            Output.printTagInfo(tagInfo);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }
}
