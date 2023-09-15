package br.edu.ufrn.rmi;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class MainRegistry {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1098);
            registry.bind("CollectorClient", new CollectorClientImpl());

            System.out.println("RMI Server OK.");
        }catch (RemoteException | AlreadyBoundException exception){
            System.err.println("Erro na inicialização do servidor: " + exception.getMessage());
        }
    }
}
