package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.Output;
import br.ufrn.lii.client.utils.TagManager;
import br.ufrn.lii.commonsdomain.GenericData;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;
import java.util.List;
import java.util.Map;

public class WriteValues {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            Map<TagItem, GenericData> dataMap = getValuesForWriting();
            List<Boolean> results = rda.writeValues(dataMap);

            if(!results.contains(Boolean.FALSE)){
                System.out.println("Escrita realizada em todos os itens.");
            }else{
                System.out.println("Erro na escrita em uma ou mais tag.");
            }

            for(TagItem tag : dataMap.keySet()){
                ProcessData data = rda.getCurrentValue(tag);

                System.out.println("Tag: " + tag.getName());
                Output.printProcessData(data);
            }
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }

    private static Map<TagItem, GenericData> getValuesForWriting() {
        TagItem tag01 = TagManager.createTagItem("Bucket Brigade.Int1", "Brigade.Int4");
        GenericData dataTag01 = new GenericData(321);

        TagItem tag02 = TagManager.createTagItem("Bucket Brigade.Money", "Brigade.Money");
        GenericData dataTag02 = new GenericData(120f);

        return Map.of(tag01, dataTag01, tag02, dataTag02);
    }

}
