package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.Output;
import br.ufrn.lii.client.utils.TagManager;
import br.ufrn.lii.commonsdomain.TagItemGroup;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;
import java.util.Map;

public class GetCurrentValues {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try {
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItemGroup group = getTagItemGroup(rda);

            Map<TagItem, ProcessData> values = rda.getCurrentValues(group);
            values.forEach((key, processData) -> {
                System.out.println("Tag: "+key);
                Output.printProcessData(processData);
            });
        }catch (RemoteException | InterruptedException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }

    private static TagItemGroup getTagItemGroup(RequestRDA rda) throws RemoteException, InterruptedException {
        TagItemGroup group = rda.createGroup("meu-grupo");

        TagItem tag01 = TagManager.createTagItem("Random.Int4", "Int4");
        TagItem tag02 = TagManager.createTagItem("Random.Real4", "Real4");

        rda.addItemsToGroup(group, tag01, tag02);
        return group;
    }

}
