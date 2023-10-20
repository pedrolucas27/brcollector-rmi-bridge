package br.ufrn.lii.client;

import br.ufrn.lii.brcollector.connection.rmi.Request;
import br.ufrn.lii.brcollector.connection.rmi.RequestRDA;

import java.net.MalformedURLException;
import java.rmi.Naming;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.List;

public class RdaBridge {

    private String host;
    private int port;
    private Request conn;
    private String name;

    public RdaBridge(String host, int port, String name){
        this.host = host;
        this.port = port;
        this.name = name;
        setup();
    }

    private void setup() {
        try {
            this.conn = (Request) Naming.lookup("rmi://" + this.host + ":" + this.port + "/" + this.name);
        } catch (MalformedURLException e) {
            System.err.println("Erro de URL malformada: " + e.getMessage());
        } catch (NotBoundException e) {
            System.err.println("Erro de objeto não vinculado: " + e.getMessage());
        } catch (RemoteException e) {
            System.err.println("Erro de RemoteException: " + e.getMessage());
        }
    }

    public RequestRDA getRequest(String serveName) throws RemoteException {
        return this.conn.getRequestRDA(serveName);
    }

    public List<String> getRdaServers() throws RemoteException {
        return this.conn.listServersRDA();
    }


}
