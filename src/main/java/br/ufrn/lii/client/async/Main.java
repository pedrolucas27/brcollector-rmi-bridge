package br.ufrn.lii.client.async;

import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;
import br.ufrn.lii.client.RdaBridge;

import java.rmi.RemoteException;

public class Main {

    public static void main(String[] args) {
        try{
            RdaBridge rdaBridge = new RdaBridge("localhost", 1098, "bridge");
            RequestRDA rda = rdaBridge.getRequest("matrikon");
            rda.connect();

            new AsyncRead(rda).execute();
        }catch (RemoteException | InterruptedException exception){
            System.err.println(exception.getMessage());
        }finally {
            System.exit(0);
        }
    }

}
