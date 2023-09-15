package br.edu.ufrn;

import br.edu.ufrn.rmi.CollectorClient;
import br.edu.ufrn.stubs.Rda.*;

import java.rmi.Naming;

public class RMIClient {

    public static void main(String[] args) {
        try {
            CollectorClient server = (CollectorClient) Naming.lookup("rmi://localhost:1098/CollectorClient");

            RequestServer requestServer = RequestServer.newBuilder()
                    .setHostname("localhost")
                    .setServer("Matrikon.OPC.Simulation.1")
                    .build();

            Connection connection = server.connection(requestServer);
            System.out.println(connection);
        } catch (Exception ex) {
            System.err.println("Erro de comunicação com o servidor: " + ex.getMessage());
        }
    }
}
