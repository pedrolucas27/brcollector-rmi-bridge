package br.edu.ufrn.server;

import br.edu.ufrn.stubs.RDAGrpc.RDAImplBase;
import br.edu.ufrn.stubs.Rda;
import io.grpc.stub.StreamObserver;

public class Collector extends RDAImplBase {

    @Override
    public void listServers(Rda.RequestHost request, StreamObserver<Rda.Servers> responseObserver) {
        super.listServers(request, responseObserver);
    }
}
