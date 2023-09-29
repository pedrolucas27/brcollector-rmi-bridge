package br.ufrn.lii.commonsdomain.process.realtime;

import br.ufrn.lii.commonsdomain.process.ProcessData;
import br.ufrn.lii.commonsdomain.util.Serial;
import br.ufrn.lii.commonsdomain.process.TagItem;

import java.io.Serializable;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.HashMap;

public interface RealtimeProcessCallback extends Serializable, Remote {

    long serialVersionUID = Serial.REALTIME_PROCESS_CALLBACK.getSerialID();

    void onDataChange(HashMap<TagItem, ProcessData> listData) throws RemoteException;
}
