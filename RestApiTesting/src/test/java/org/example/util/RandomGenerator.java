package org.example.util;

import org.slf4j.Logger;

import java.util.Random;

public class RandomGenerator {
    private static final Logger logger = LoggerUtil.getLogger(RandomGenerator.class);
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";

    public static String getRandomText(int length) {
        logger.info(String.format("Создание строки, размером %d", length));
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(CHARACTERS.length());
            sb.append(CHARACTERS.charAt(index));
        }
        return sb.toString();
    }
}
