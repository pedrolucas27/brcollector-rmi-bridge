package br.ufrn.lii.bridge;

import br.ufrn.lii.brcollector.connection.rmi.*;
import br.ufrn.lii.bridge.config.OpcConfig;
import br.ufrn.lii.bridge.config.rda.Parameters;
import br.ufrn.lii.bridge.config.utils.RDAConfigurationJsonReader;
import com.fasterxml.jackson.core.JsonProcessingException;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Collections;
import java.util.List;

public class RequestBridgeImpl extends UnicastRemoteObject implements Request {

    private OpcConfig opcConfig;

    public RequestBridgeImpl() throws RemoteException {
        super();
        this.opcConfig = getOpcConfig();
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
        return opcConfig.getRdaGroups();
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
        Parameters parameters = opcConfig.getServerByGroupName(serverName).getParameters();
        return new RequestRDAImpl(parameters.getHostname(), parameters.getServerName(), opcConfig.getConnection());
    }

    @Override
    public RequestAD getRequestAD(String serverName) throws RemoteException {
        throw new UnsupportedOperationException();
    }

    private OpcConfig getOpcConfig() throws RuntimeException {
        try {
            return RDAConfigurationJsonReader.convertJsonToOpcConfig("config.json");
        }catch (JsonProcessingException ex){
            throw new RuntimeException(ex.getMessage(), ex);
        }
    }

}
