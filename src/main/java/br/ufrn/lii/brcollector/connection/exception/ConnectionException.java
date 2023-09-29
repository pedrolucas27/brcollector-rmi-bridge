package br.ufrn.lii.brcollector.connection.exception;


/**
 * Representa uma exceção gerada por uma falha de conexão com o servidor.
 *
 * @author Guga
 */
public class ConnectionException extends Exception {

    public static final String CONNECTION_UNAVAIBLE = "Servidor Indisponível";

    /**
     * Cria uma nova exceção.
     */
    public ConnectionException() {
        super();
    }

    /**
     * Cria uma nova exceção a partir de uma determinada mensagem.
     *
     * @param message mensagem que identifica a exceção
     */
    public ConnectionException(String message) {
        super(message);
    }

    /**
     * Cria uma nova exceção a partir de uma causa ocorrida.
     *
     * @param cause causa da exceção lançada
     */
    public ConnectionException(Throwable cause) {
        super(cause);
    }

    /**
     * Cria uma nova exceção a partir de uma determinada mensagem e causa ocorrida.
     *
     * @param message mensagem que identifica a exceção
     * @param cause causa da exceção lançada
     */
    public ConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
