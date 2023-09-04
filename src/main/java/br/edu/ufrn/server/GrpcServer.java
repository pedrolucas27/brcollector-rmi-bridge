package br.edu.ufrn.server;

import io.grpc.Server;
import io.grpc.ServerBuilder;

import java.io.IOException;

public class GrpcServer {

    static final int PORT = 9090;

    public static void main(String[] args) throws IOException, InterruptedException {
        Server server = ServerBuilder.forPort(PORT).addService(new Collector()).build();

        server.start();

        System.out.println("Iniciando na porta "+server.getPort());

        server.awaitTermination();
    }
}
