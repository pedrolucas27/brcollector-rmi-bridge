package br.edu.ufrn.rmi;

import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.RDAGrpc.RDABlockingStub;
import br.edu.ufrn.stubs.Rda.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.util.Iterator;

public class CollectorClientImpl extends UnicastRemoteObject implements CollectorClient {

    private ManagedChannel managedChannel;
    private RDABlockingStub rdaBlockingStub;

    public CollectorClientImpl(String host, int port) throws RemoteException {
        managedChannel = ManagedChannelBuilder.forAddress(host, port).usePlaintext().build();
        rdaBlockingStub = RDAGrpc.newBlockingStub(managedChannel);
    }

    public CollectorClientImpl() throws RemoteException {
        managedChannel = ManagedChannelBuilder.forAddress("10.7.155.161", 5050).usePlaintext().build();
        rdaBlockingStub = RDAGrpc.newBlockingStub(managedChannel);
    }


    @Override
    public Connection connection(RequestServer rs) {
        return rdaBlockingStub.connect(rs);
    }

    @Override
    public Group createGroup(RequestGroup cg) {
        return rdaBlockingStub.createGroup(cg);
    }

    @Override
    public ItemResponse addItems(RequestItem ri) throws RemoteException {
        return rdaBlockingStub.addItems(ri);
    }

    @Override
    public Iterator<SingleValue> startStream(RequestGroupName rgn) throws RemoteException {
        return rdaBlockingStub.startStream(rgn);
    }

    @Override
    public SingleValue readCurrentValue(RequestItemId rii) throws RemoteException {
        return rdaBlockingStub.readCurrentValue(rii);
    }


}
