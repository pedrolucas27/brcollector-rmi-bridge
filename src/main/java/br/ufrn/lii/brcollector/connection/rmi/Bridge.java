package br.ufrn.lii.brcollector.connection.rmi;

import br.ufrn.lii.bridge.RequestBridgeImpl;
import br.ufrn.lii.bridge.config.OpcConfig;
import br.ufrn.lii.bridge.config.utils.RDAConfigurationJsonReader;
import br.ufrn.lii.bridge.config.utils.XmlConfigurationConverter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.xml.sax.SAXException;

import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Bridge {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    public static void main(String[] args) throws IOException, AlreadyBoundException, ParserConfigurationException, SAXException {
        Path parentDirectory = Paths.get(System.getProperty("user.dir")).resolve("config");

        if(!Files.exists(parentDirectory.resolve("config.json"))){
            XmlConfigurationConverter converter = new XmlConfigurationConverter(parentDirectory);
            converter.convertToNewBrCollectorConfig("configs-service-BRCollector.xml");
        }

        RDAConfigurationJsonReader reader = new RDAConfigurationJsonReader(parentDirectory);
        OpcConfig opcConfig = reader.convertJsonToOpcConfig("config.json");

        new Bridge().registry(new RequestBridgeImpl(opcConfig));
    }

    public void registry(RequestBridgeImpl requestImpl) throws RemoteException, AlreadyBoundException {
        logger.info("Iniciando o registro do serviço RMI...");

        Registry registry = LocateRegistry.createRegistry(1098);
        registry.bind("bridge", requestImpl);

        logger.info("Registro do serviço RMI concluído com sucesso.");
    }
}
