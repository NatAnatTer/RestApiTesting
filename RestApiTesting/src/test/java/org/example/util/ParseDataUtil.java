package org.example.util;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.object.ConfigTestObject;
import org.slf4j.Logger;

import java.io.File;
import java.io.IOException;

public class ParseDataUtil {
    private static final Logger logger = LoggerUtil.getLogger(ParseDataUtil.class);
    private static final ConfigTestObject configTestObject;
    private static final File fileTest = new File("src/test/resources/config_test.json");

    static {
        try {
            configTestObject = parseFile(fileTest, ConfigTestObject.class);
            logger.info("Чтение тестового файла");
        } catch (IOException e) {
            logger.error(String.format("Файл не прочитан, ошибка: %s", e));
            throw new RuntimeException(e);
        }
    }

    public static <T> T parseFile(File file, Class<T> clazz) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        T configObject;
        configObject = objectMapper.readValue(file, clazz);
        return configObject;
    }

    public static ConfigTestObject getConfigTestObject() {
        return configTestObject;
    }

}
