package br.ufrn.lii.client.async;

import br.ufrn.lii.client.utils.Output;
import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.process.TagItem;
import br.ufrn.lii.commonsdomain.process.realtime.RealtimeProcessCallback;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;

public class ReadCallBack extends UnicastRemoteObject implements RealtimeProcessCallback {
    private static final long serialVersionUID = 4240184983012486818L;

    protected ReadCallBack() throws RemoteException {
        super();
    }

    @Override
    public void onDataChange(HashMap<TagItem, ProcessData> data) throws RemoteException {
        data.forEach((tag, processData) -> {
            System.out.println("Tag: "+ tag);
            Output.printProcessData(processData);
        });
    }
}
