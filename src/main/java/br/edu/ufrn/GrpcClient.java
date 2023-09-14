package br.edu.ufrn;

import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.RDAGrpc.RDABlockingStub;
import br.edu.ufrn.stubs.Rda.*;
import io.grpc.ManagedChannel;
import io.grpc.ManagedChannelBuilder;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

public class GrpcClient {

    static final String HOST = "10.7.155.161";
    static final int PORT = 5050;


    public static void main(String[] args) {
        ManagedChannel managedChannel = ManagedChannelBuilder.forAddress(HOST, PORT).usePlaintext().build();

        RDABlockingStub rdaBlockingStub = RDAGrpc.newBlockingStub(managedChannel);

        RequestServer requestServer = RequestServer.newBuilder()
                .setHostname("localhost")
                .setServer("Matrikon.OPC.Simulation.1")
                .build();
        Connection connection = rdaBlockingStub.connect(requestServer);

        RequestGroup requestGroup = RequestGroup.newBuilder()
                .setGroupName("root")
                .setConnectionId(connection.getConnectionId())
                .setPercentDeadband(0.03f)
                .setUpdateRate(100)
                .build();
        Group group = rdaBlockingStub.createGroup(requestGroup);

        RequestItem requestItem = RequestItem.newBuilder()
                .setConnectionId(connection.getConnectionId())
                .setGroupName("root")
                .addItemId("Random.Int4")
                .build();
        ItemResponse itemResponse = rdaBlockingStub.addItems(requestItem);

        System.out.println(itemResponse);

        RequestGroupName requestGroupName = RequestGroupName.newBuilder()
                .setConnectionId(connection.getConnectionId())
                .setGroupName(group.getGroupName())
                .build();

        long inicio = System.currentTimeMillis();
        try {
            Iterator<SingleValue> streams = rdaBlockingStub.startStream(requestGroupName);
            streams.forEachRemaining(singleValue -> System.out.println(singleValue.getValue().getValue()));
        }catch (Exception ex){
            System.err.println(ex.getCause());
            //ex.printStackTrace();
        }
        long fim = System.currentTimeMillis();

        System.out.println("Duração: "+ (fim - inicio) + "ms");


    }
}