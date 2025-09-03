package org.example.util;

import org.slf4j.Logger;

import java.util.Random;

public class RandomGenerator {
    private static final Logger logger = LoggerUtil.getLogger(RandomGenerator.class);
    public static String getRandomText(int length) {
        logger.info(String.format("Создание строки, размером %d", length));
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        Random random = new Random();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int index = random.nextInt(characters.length());
            sb.append(characters.charAt(index));
        }
        return sb.toString();
    }
}
