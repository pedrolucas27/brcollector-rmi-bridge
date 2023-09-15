package br.edu.ufrn.rmi;

import br.edu.ufrn.stubs.Rda.*;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface CollectorClient extends Remote {

    Connection connection(RequestServer rs) throws RemoteException;

    Group createGroup(RequestGroup cg) throws RemoteException;

}
