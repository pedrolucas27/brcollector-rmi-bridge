package br.edu.ufrn;

import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.RDAGrpc.*;
import br.edu.ufrn.stubs.Rda.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class GrpcClient {

    static final String HOST = "localhost";
    static final int PORT = 9090;

    public static void main(String[] args) {
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress(HOST, PORT).usePlaintext().build();

        RDABlockingStub rdaBlockingStub = RDAGrpc.newBlockingStub(managedChannel);

        RequestHost requestHost = RequestHost.newBuilder().setHostname("address-windows").build();
        Servers servers = rdaBlockingStub.listServers(requestHost);

        servers.getNameList().forEach(System.out::println);

    }
}