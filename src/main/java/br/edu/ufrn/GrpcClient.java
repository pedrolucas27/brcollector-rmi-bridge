package br.edu.ufrn;

import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.RDAGrpc.RDABlockingStub;
import br.edu.ufrn.stubs.Rda.Connection;
import br.edu.ufrn.stubs.Rda.RequestItemId;
import br.edu.ufrn.stubs.Rda.RequestServer;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

public class GrpcClient {

    static final String HOST = "10.7.155.161";
    static final int PORT = 5050;

    public static void main(String[] args) {
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress(HOST, PORT).usePlaintext().build();

        RDABlockingStub rdaBlockingStub = RDAGrpc.newBlockingStub(managedChannel);

        /*
        RequestHost requestHost = RequestHost.newBuilder().setHostname("localhost").build();
        Servers servers = rdaBlockingStub.listServers(requestHost);

        servers.getNameList().forEach(System.out::println);
        */

        RequestServer requestServer = RequestServer.newBuilder()
                .setHostname("localhost")
                .setServer("Matrikon.OPC.Simulation.1")
                .build();
        Connection connection = rdaBlockingStub.connect(requestServer);


        RequestItemId requestItemId = RequestItemId.newBuilder()
                .setConnectionId(connection.getConnectionId())
                .setItemId("Random.Int4")
                .build();

        for(int i = 0; i < 10000; i++){
            new Thread(new BRTask(managedChannel, requestItemId)).start();
        }

    }
}