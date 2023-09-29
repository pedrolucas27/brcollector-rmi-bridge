package br.ufrn.lii.brcollector.connection.rmi;

import br.edu.ufrn.bridge.RequestBridgeImpl;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class BridgeRegistry {

    public static void main(String[] args) {
        try {

            Registry registry = LocateRegistry.createRegistry(1098);
            registry.bind("bridge", new RequestBridgeImpl());

            System.out.println("RMI Server OK.");
        }catch (RemoteException | AlreadyBoundException exception){
            System.err.println("Erro na inicialização do servidor: " + exception.getMessage());
        }
    }
}
