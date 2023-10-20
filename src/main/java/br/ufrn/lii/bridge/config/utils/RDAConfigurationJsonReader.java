package br.ufrn.lii.bridge.config.utils;

import br.ufrn.lii.bridge.config.OpcConfig;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;

public class RDAConfigurationJsonReader {

    private static Map<String, Object> readJsonOpcConfig(String name) throws RuntimeException {
        try (InputStream inputStream = RDAConfigurationJsonReader.class.getClassLoader().getResourceAsStream(name)) {
            if (inputStream != null) {
                return new ObjectMapper().readValue(inputStream, new TypeReference<HashMap<String, Object>>() {});
            } else {
                throw new IOException("Config file not found");
            }
        } catch (IOException e) {
            throw new RuntimeException("Error while reading config.json", e);
        }
    }

    public static OpcConfig convertJsonToOpcConfig(String name) throws JsonProcessingException {
        String jsonString = convertToString(readJsonOpcConfig(name));
        return new ObjectMapper().readValue(jsonString, OpcConfig.class);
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
