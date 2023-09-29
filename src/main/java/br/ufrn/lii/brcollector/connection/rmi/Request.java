package br.ufrn.lii.brcollector.connection.rmi;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

/**
 * Interface que define o protocolo de comunicação com o BRCollector.
 *
 * @author Rivaldo
 */
public interface Request extends Remote {

    public static final int ALARM = 1;
    public static final int EVENT = 2;
    public static final int ALARM_EVENT = 3;

    /**
     * Lista os servidores disponíveis no BR-Collector para se obter dados de alarmes e eventos em tempo real.
     *
     * @return Lista de servidores disponíveis
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<String> listServersRAE() throws RemoteException;

    /**
     * Lista os servidores disponíveis no BR-Collector para se obter dados histórico de alarmes e eventos.
     *
     * @return Lista de servidores disponíveis
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector
     */
    List<String> listServersHAE() throws RemoteException;

    /**
     * Lista os servidores disponíveis no BR-Collector para se obter dados. histórico de variáveis de processo.
     *
     * @return Lista de servidores disponíveis.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    List<String> listServersHDA() throws RemoteException;

    /**
     * Lista os servidores disponíveis no BR-Collector para se obter dados de processo em tempo real.
     *
     * @return Lista de servidores disponíveis.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    List<String> listServersRDA() throws RemoteException;

    /**
     * Lista os servidores disponíveis no BR-Collector para se obter dados de racionalização de alarmes.
     *
     * @return Lista de servidores disponíveis.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    List<String> listServersAD() throws RemoteException;

    /**
     * Cria uma interface de comunicação com um determinado servidor histórico de alarmes e eventos.
     *
     * @param serverName Identificador do servidor que se deseja conectar.
     * @return Instância para a <code>RequestHAE</code> ou null em caso de falha.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    RequestHAE getRequestHAE(String serverName) throws RemoteException;

    /**
     * Cria uma interface de comunicação com um determinado servidor de dados em tempo real de alarmes/eventos.
     *
     * @param serverName Identificador do servidor que se deseja conectar.
     * @return Instância para a <code>RequestRAE</code> ou null em caso de falha.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    RequestRAE getRequestRAE(String serverName) throws RemoteException;

    /**
     * Cria uma interface de comunicação com um determinado servidor histórico de variáveis de processo.
     *
     * @param serverName Identificador do servidor que se deseja conectar.
     * @return Instância para a <code>RequestHDA</code> ou null em caso de falha.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    RequestHDA getRequestHDA(String serverName) throws RemoteException;

    /**
     * Cria uma interface de comunicação com um determinado servidor de tempo real de variáveis de processo.
     *
     * @param serverName Identificador do servidor que se deseja conectar.
     * @return Instância para a <code>RequestRDA</code> ou null em caso de falha.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    RequestRDA getRequestRDA(String serverName) throws RemoteException;

    /**
     * Cria uma interface de comunicação com um determinado servidor de informações de racionalização de alarmes.
     *
     * @param serverName Identificador do servidor que se deseja conectar.
     * @return Instância para a <code>RequestAD</code> ou null em caso de falha.
     * @throws RemoteException Exceção disparada em caso de falha de comunicação com o BR-Collector.
     */
    RequestAD getRequestAD(String serverName) throws RemoteException;
}
