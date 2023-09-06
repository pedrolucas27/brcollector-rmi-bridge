package br.edu.ufrn;

import br.edu.ufrn.stubs.RDAGrpc;
import br.edu.ufrn.stubs.RDAGrpc.RDABlockingStub;
import br.edu.ufrn.stubs.Rda.*;
import io.grpc.ManagedChannel;

import static java.lang.Thread.sleep;

public class BRTask implements Runnable{

    private RDABlockingStub rdaBlockingStub;
    private RequestItemId requestItemId;

    public BRTask(ManagedChannel managedChannel, RequestItemId requestItemId){
        this.rdaBlockingStub = RDAGrpc.newBlockingStub(managedChannel);
        this.requestItemId = requestItemId;
    }

    @Override
    public void run() {
        while (true){
            try {
                SingleValue singleValue = rdaBlockingStub.readCurrentValue(requestItemId);
                System.out.println(singleValue.getValue().getValue());
                sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
