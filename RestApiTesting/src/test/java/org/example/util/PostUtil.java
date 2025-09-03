package org.example.util;

import org.example.model.PostModel;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.lessThanOrEqualTo;

public class PostUtil {
    public static PostModel generateObject(int userId) {
        return new PostModel(userId, userId, RandomGenerator.getRandomText(8), RandomGenerator.getRandomText(10));
    }

    public static void checkIfListElementsInOrder(List<Integer> listIds) {
        for (int i = 0; i < listIds.size() - 1; i++) {
            assertThat(String.format("Element at index %d should be <= next element", i),
                    listIds.get(i), lessThanOrEqualTo(listIds.get(i + 1)));
        }
    }
}
