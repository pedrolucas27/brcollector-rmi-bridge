package br.ufrn.lii.brcollector.connection.rmi;

import br.ufrn.lii.bridge.RequestBridgeImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Bridge {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    public static void main(String[] args) throws RemoteException, AlreadyBoundException {
        /*
            1 - Inicia procurando arquivo xml de configuração em config (pasta externa)
            2 - Encontrou ?
                Sim -> Converte para Arquivo de Configuração Json
                Não -> Segue
            3 - Inicia busca pelo o arquivo json de configuração afim de extrair as informações
         */
        // checa se existe configuração para o serviço


        new Bridge().registry(new RequestBridgeImpl());

        Path parentDirectory = Paths.get(System.getProperty("user.dir"));;

        // Crie um objeto Path para o subdiretório
        Path subDirectory = parentDirectory.resolve("config");


        //Validando existencia
        //System.out.println(Files.exists(subDirectory));

    }

    public void registry(RequestBridgeImpl requestImpl) throws RemoteException, AlreadyBoundException {
        logger.info("Iniciando o registro do serviço RMI...");

        Registry registry = LocateRegistry.createRegistry(1098);
        registry.bind("bridge", requestImpl);

        logger.info("Registro do serviço RMI concluído com sucesso.");
    }
}
