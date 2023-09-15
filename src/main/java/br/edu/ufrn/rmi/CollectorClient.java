package br.edu.ufrn.rmi;

import br.edu.ufrn.stubs.Rda.*;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Iterator;

public interface CollectorClient extends Remote  {

    Connection connection(RequestServer rs) throws RemoteException;

    Group createGroup(RequestGroup cg) throws RemoteException;

    ItemResponse addItems(RequestItem ri) throws RemoteException;

    Iterator<SingleValue> startStream(RequestGroupName rgn) throws RemoteException;

    SingleValue readCurrentValue(RequestItemId rii) throws RemoteException;

}
