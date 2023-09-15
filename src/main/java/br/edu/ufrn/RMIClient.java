package br.edu.ufrn;

import br.edu.ufrn.rmi.CollectorClient;
import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.Rda.*;

import java.rmi.Naming;
import java.rmi.RemoteException;
import java.util.Iterator;
import java.util.Objects;

public class RMIClient {

    public static void main(String[] args) {
        CollectorClient server = null;
        try {
            server = (CollectorClient) Naming.lookup("rmi://10.7.155.161:1098/CollectorClient");
        } catch (Exception ex) {
            System.err.println("Erro de comunicação com o servidor: " + ex.getMessage());
        }

        try {
            if(Objects.nonNull(server)){
                RequestServer requestServer = RequestServer.newBuilder()
                        .setHostname("localhost")
                        .setServer("Matrikon.OPC.Simulation.1")
                        .build();
                Connection connection = server.connection(requestServer);

                RequestGroup requestGroup = RequestGroup.newBuilder()
                        .setGroupName("root")
                        .setConnectionId(connection.getConnectionId())
                        .setPercentDeadband(0.03f)
                        .setUpdateRate(100)
                        .build();
                Group group = server.createGroup(requestGroup);

                RequestItem requestItem = RequestItem.newBuilder()
                        .setConnectionId(connection.getConnectionId())
                        .setGroupName("root")
                        .addItemId("Random.Int4")
                        .build();
                server.addItems(requestItem);

                RequestGroupName requestGroupName = RequestGroupName.newBuilder()
                        .setConnectionId(connection.getConnectionId())
                        .setGroupName(group.getGroupName())
                        .build();

                try {
                    Iterator<SingleValue> streams = server.startStream(requestGroupName);
                    streams.forEachRemaining(singleValue -> System.out.println(singleValue.getValue().getValue()));
                }catch (Exception ex){
                    ex.printStackTrace();
                }

            }
        }catch (RemoteException ex){
            System.err.println(ex.getMessage());
        }
    }
}
