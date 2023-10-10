package br.ufrn.lii.bridge;

import br.ufrn.lii.brcollector.connection.rmi.*;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class RequestBridgeImpl extends UnicastRemoteObject implements Request {

    public RequestBridgeImpl() throws RemoteException {
        super();
    }

    @Override
    public List<String> listServersRAE() throws RemoteException {
        return Collections.emptyList();
    }

    @Override
    public List<String> listServersHAE() throws RemoteException {
        return Collections.emptyList();
    }

    @Override
    public List<String> listServersHDA() throws RemoteException {
        return Collections.emptyList();
    }

    @Override
    public List<String> listServersRDA() throws RemoteException {
        return Arrays.asList("matrikon", "graybox"); // Lendo do application.proprerties
    }

    @Override
    public List<String> listServersAD() throws RemoteException {
        return Collections.emptyList();
    }

    @Override
    public RequestHAE getRequestHAE(String serverName) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    @Override
    public RequestRAE getRequestRAE(String serverName) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    @Override
    public RequestHDA getRequestHDA(String serverName) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    @Override
    public RequestRDA getRequestRDA(String serverName) throws RemoteException {
        return new RequestRDAImpl("localhost", "Matrikon.OPC.Simulation.1");
    }

    @Override
    public RequestAD getRequestAD(String serverName) throws RemoteException {
        throw new UnsupportedOperationException();
    }
}
