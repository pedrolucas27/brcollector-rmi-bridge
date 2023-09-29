package br.ufrn.lii.brcollector.connection.rmi;

import java.io.Serializable;
import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Esta classe representa uma conexao ativa com um servidor. Sua instancia eh construida pela API apos uma conexao
 * bem-sucedida. O tipo de conexao pode ser consultado atraves da funcao {@code getSlot()}. <p> Para liberar recursos,
 * apos o uso desta conexao, deve-se invocar o metodo {@code disconnect()} desta classe ou o metodo
 * {@code ConnectionProvider.disconnect(Connection)}.
 *
 * @author Marcelo
 */
public interface Connection extends Remote, Serializable {

    /**
     * Realiza a conexão com o servidor.
     *
     * @return <code>true</code> caso a conexão seja bem sucedida ou <code>false</code> caso contrário
     * @throws RemoteException caso ocorra alguma falha na comunicação
     */
    boolean connect() throws RemoteException;

    /**
     * Encerra a conexão ativa com o servidor.
     *
     * @return <code>true</code> caso a conexão seja encerrada com sucesso e <code>false</code> caso contrário
     * @throws RemoteException caso ocorra alguma falha na comunicação
     */
    boolean disconnect() throws RemoteException;

    /**
     * Verifica se existe uma conexão ativa com o servidor.
     *
     * @return <code>true</code> caso o servidor esteja conectado e <code>false</code> caso contrário
     * @throws RemoteException caso ocorra alguma falha na comunicação
     */
    boolean isConnected() throws RemoteException;

    /**
     * Recupera o nome do servidor associado a este request.
     * @return o nome do servidor
     * @throws RemoteException caso ocorra alguma falha na comunicação
     */
    String getServerName() throws RemoteException;
}
