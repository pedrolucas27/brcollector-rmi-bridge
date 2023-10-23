package br.ufrn.lii.bridge.config.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

public class XmlConfigurationConverter {

    private final Logger logger = LoggerFactory.getLogger(this.getClass());

    private Path pathConfig;

    public XmlConfigurationConverter(Path pathConfig){
        this.pathConfig = pathConfig;
    }

    public void convertToNewBrCollectorConfig(String xmlName) throws ParserConfigurationException, IOException, SAXException {
        logger.info("Iniciando a conversão de configuração XML para o novo formato BrCollector...");

        Document document = parseXmlDocument(xmlName);

        NodeList slotRealTimeDANodes = document.getDocumentElement().getElementsByTagName("slotRealTimeDA");
        if (slotRealTimeDANodes.getLength() == 0) {
            logger.error("Nenhuma configuração RDA encontrada no XML.");
            throw new RuntimeException("No RDA settings were found in the XML.");
        }

        Node listGroupsNode = findListGroupsNode(slotRealTimeDANodes.item(0).getChildNodes());
        Element listGroupsElement = (Element) listGroupsNode;

        JsonNode connectionJson = createGrpcConnection();
        ArrayNode rdaJson = parseRedundantGroups(listGroupsElement);

        ObjectNode jsonNodes = new ObjectMapper().createObjectNode();
        jsonNodes.set("connection", connectionJson);

        ObjectNode rdaObject = new ObjectMapper().createObjectNode();
        rdaObject.set("servers", rdaJson);
        jsonNodes.set("rda", rdaObject);

        String jsonString = new ObjectMapper()
                .writerWithDefaultPrettyPrinter()
                .writeValueAsString(jsonNodes);

        this.createJsonConfigFile(jsonString);
        logger.info("Conversão de configuração XML concluída com sucesso.");
    }

    private void createJsonConfigFile(String content) throws IOException {
        final String FINAL_PATH = pathConfig.resolve("config.json").toString();
        try (FileWriter fileWriter = new FileWriter(FINAL_PATH)) {
            fileWriter.write(content);
            fileWriter.close();
            logger.info("Arquivo criado em ... ".concat(pathConfig.toString()));
        }
    }

    private Document parseXmlDocument(String xmlName) throws IOException, ParserConfigurationException, SAXException {
        logger.info("Convertendo XML em Document...");

        Path xmlPath = pathConfig.resolve(xmlName);

        if (!Files.exists(xmlPath)) {
            logger.error("Arquivo XML não encontrado: " + xmlPath);
            throw new IOException("Arquivo XML não encontrado: " + xmlPath);
        }

        try (InputStream inputStream = Files.newInputStream(xmlPath)) {
            DocumentBuilder documentBuilder = DocumentBuilderFactory.newInstance().newDocumentBuilder();
            return documentBuilder.parse(inputStream);
        }
    }

    private Node findListGroupsNode(NodeList nodeList) {
        logger.info("Extraindo grupos do documento...");

        for (int i = 0; i < nodeList.getLength(); i++) {
            if (nodeList.item(i).getNodeName().equals("listGroups")) {
                return nodeList.item(i);
            }
        }

        logger.error("Erro na extração de grupos.");
        throw new RuntimeException("Unable to find group settings for RDA in the XML.");
    }

    private ArrayNode parseRedundantGroups(Element listGroupsElement) {
        NodeList redundantGroupNodes = listGroupsElement.getElementsByTagName("br.ufrn.lii.brcollector.modelo.dominio.RedundantGroup");

        ArrayNode servers = new ObjectMapper().createArrayNode();
        for (int i = 0; i < redundantGroupNodes.getLength(); i++) {
            Element redundantGroupElement = (Element) redundantGroupNodes.item(i);
            servers.add(parseServer(redundantGroupElement));
        }

        return servers;
    }

    private JsonNode parseServer(Element redundantGroupElement) {
        String groupName = redundantGroupElement.getElementsByTagName("groupName").item(0).getTextContent();
        return new ObjectMapper().createObjectNode()
                .put("groupName", groupName)
                .put("type", "opcda")
                .set("parameters", parseParameters(redundantGroupElement));
    }

    private JsonNode parseParameters(Element redundantGroupElement) {
        String hostname = redundantGroupElement.getElementsByTagName("hostServer").item(0).getTextContent();
        String serverName = redundantGroupElement.getElementsByTagName("serverName").item(0).getTextContent();
        return new ObjectMapper().createObjectNode()
                .put("hostname", hostname)
                .put("serverName", serverName);
    }

    private JsonNode createGrpcConnection() {
        return new ObjectMapper().createObjectNode()
                .put("hostname", "localhost")
                .put("port", 5050);
    }
}
