package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.Output;
import br.ufrn.lii.client.utils.TagManager;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.history.TagInfo;

import java.rmi.RemoteException;
import java.util.Map;

public class GetTagsInfos {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItem tag01 = TagManager.createTagItem("Random.Int4","Random.Int4");
            TagItem tag02 = TagManager.createTagItem("Random.Real8", "Random.Real8");
            TagItem tag03 = TagManager.createTagItem("Bucket Brigade.Money", "Bucket Brigade.Money");

            Map<String, TagInfo> tagsInfos = rda.getTagInfos(tag01, tag02, tag03);
            tagsInfos.forEach((key, value) -> Output.printTagInfo(value));
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }
}
