package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.Output;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.rmi.RemoteException;

public class GetCurrentValue {

    public static void main(String[] args) throws RemoteException {
        RequestRDA rda = null;

        try {
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            TagItem tagInt = new TagItem();
            tagInt.setIdStr("Random.Int4");

            ProcessData processData = rda.getCurrentValue(tagInt);
            Output.printProcessData(processData);
        }catch (RemoteException exception){
            System.err.println(exception.getMessage());
        }finally {
            if(rda != null) rda.disconnect();
        }
    }

}
