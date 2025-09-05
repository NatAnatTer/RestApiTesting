package org.example.util;

import org.example.model.PostModel;
import org.slf4j.Logger;

import java.util.List;
import java.util.stream.IntStream;

public class PostUtil {
    private static final Logger logger = LoggerUtil.getLogger(PostUtil.class);

    public static PostModel generateObject(int userId, int countOfTitle, int countOfBody) {
        logger.info("Создаем случайным образом объект PostModel");
        return new PostModel(userId, null, RandomGenerator.getRandomText(countOfTitle), RandomGenerator.getRandomText(countOfBody));
    }

    public static Boolean checkIfListElementsInOrder(List<PostModel> listPosts) {
        logger.info("Проверяем сортировку листа по возрастанию");
        List<Integer> listIds = listPosts.stream()
                .map(PostModel::getId)
                .toList();
        return IntStream.range(0, listIds.size() - 1)
                .allMatch(i -> listIds.get(i).compareTo(listIds.get(i + 1)) <= 0);
    }
}
