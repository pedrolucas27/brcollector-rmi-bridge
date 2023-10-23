package br.ufrn.lii.bridge.config.utils;

import br.ufrn.lii.bridge.config.OpcConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;

public class RDAConfigurationJsonReader {

    private static final Logger LOGGER = LoggerFactory.getLogger(RDAConfigurationJsonReader.class);

    private Path pathConfig;

    public RDAConfigurationJsonReader(Path pathConfig){
        this.pathConfig = pathConfig;
    }

    public Map<String, Object> readJsonOpcConfig(String name) throws RuntimeException, IOException {
        LOGGER.info("Lendo arquivo de configuração json: "+name);

        Path jsonPath = pathConfig.resolve(name);

        if (!Files.exists(jsonPath)) {
            LOGGER.error("Arquivo Json não encontrado: " + jsonPath);
            throw new IOException("Arquivo de configuração Json não encontrado: " + name);
        }

        try (InputStream inputStream = Files.newInputStream(jsonPath)) {
            return new ObjectMapper().readValue(inputStream, new TypeReference<HashMap<String, Object>>() {});
        }
    }

    public OpcConfig convertJsonToOpcConfig(String name) throws IOException {
        LOGGER.info("Convertendo configuração json: " + name);

        try {
            String jsonString = convertToString(readJsonOpcConfig(name));
            return new ObjectMapper().readValue(jsonString, OpcConfig.class);
        } catch (JsonProcessingException e) {
            LOGGER.error("Erro ao converter JSON para OpcConfig: " + e.getMessage());
            throw new IOException("Erro ao converter JSON para OpcConfig: " + e.getMessage());
        }
    }


    private static String convertToString(Map<String, Object> data) throws RuntimeException{
        ObjectMapper objectMapper = new ObjectMapper();
        try {
            return objectMapper.writeValueAsString(data);
        } catch (IOException e) {
            throw new RuntimeException("Error while converting to string: " + e.getMessage(), e);
        }
    }
}
