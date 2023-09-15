package br.edu.ufrn;

import br.edu.ufrn.rmi.CollectorClient;
import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.Rda.*;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.Iterator;
import java.util.Objects;

public class RMIClient {

    public static void main(String[] args) {
        CollectorClient server = null;
        try {
            server = (CollectorClient) Naming.lookup("rmi://10.7.155.161:1098/CollectorClient");
        } catch (NotBoundException  ex) {
            System.err.println("Serviço não registrado: " + ex.getMessage());
        }catch (MalformedURLException malformedURLException){
            System.err.println("Endereço inválido: "+malformedURLException.getMessage());
        }catch (RemoteException remoteException){
            System.err.println("Erro na comunicação com o servidor: "+remoteException.getMessage());
        }

        try {
            if(Objects.nonNull(server)){
                RequestServer requestServer = RequestServer.newBuilder()
                        .setHostname("localhost")
                        .setServer("Matrikon.OPC.Simulation.1")
                        .build();
                Connection connection = server.connection(requestServer);
                System.out.println(connection);

                RequestGroup requestGroup = RequestGroup.newBuilder()
                        .setGroupName("root")
                        .setConnectionId(connection.getConnectionId())
                        .setPercentDeadband(0.03f)
                        .setUpdateRate(100)
                        .build();
                Group group = server.createGroup(requestGroup);
                System.out.println(group);


                RequestItem requestItem = RequestItem.newBuilder()
                        .setConnectionId(connection.getConnectionId())
                        .setGroupName("root")
                        .addItemId("Random.Int4")
                        .build();
                ItemResponse ir = server.addItems(requestItem);
                System.out.println(ir);

                RequestGroupName requestGroupName = RequestGroupName.newBuilder()
                        .setConnectionId(connection.getConnectionId())
                        .setGroupName(group.getGroupName())
                        .build();
                System.out.println(requestGroupName);

                RequestItemId requestItemId = RequestItemId.newBuilder()
                        .setConnectionId(connection.getConnectionId())
                        .setItemId("Random.Int4")
                        .build();
                SingleValue singleValue = server.readCurrentValue(requestItemId);
                System.out.println(singleValue.getValue());

                /*
                try {
                    Iterator<SingleValue> streams = server.startStream(requestGroupName);
                    streams.forEachRemaining(singleValue -> System.out.println(singleValue.getValue().getValue()));
                }catch (Exception ex){
                    ex.printStackTrace();
                }
                */

            }
        }catch (RemoteException ex){
            System.err.println(ex.getMessage());
        }
    }
}
