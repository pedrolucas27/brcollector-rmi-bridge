package br.ufrn.lii.client.async;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.utils.TagManager;
import br.ufrn.lii.commonsdomain.ProcessVariableSubscription;

import java.rmi.RemoteException;
import java.util.concurrent.TimeUnit;

public class AsyncRead {

    protected RequestRDA rda;

    public AsyncRead(RequestRDA rda) {
        this.rda = rda;
    }

    public void execute() throws RemoteException, InterruptedException {
        int updateRate = 10;
        float deadBand = 0.01f;

        ProcessVariableSubscription subscription = rda.createSubscription("subscription", Boolean.TRUE, updateRate, deadBand, new ReadCallBack());

        rda.addItemsToSubscription(subscription, TagManager.createTagItem("Random.Int4", "Int4"));
        rda.addItemsToSubscription(subscription, TagManager.createTagItem("Random.Real8", "Real8"));

        TimeUnit.SECONDS.sleep(20);

        rda.removeSubscription(subscription);

        System.out.println("Desconectando...");
        rda.disconnect();
    }
}
