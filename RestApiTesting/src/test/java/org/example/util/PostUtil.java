package org.example.util;

import org.example.model.PostModel;

import java.util.List;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.lessThanOrEqualTo;

public class PostUtil {
    public static PostModel generateObject(int userId){
       return new PostModel(userId, userId, RandomGenerator.getRandomText(8), RandomGenerator.getRandomText(10));
    }
    public static void checkIfListElementsInOrder(List<Integer> listIds){
        for (int i = 0; i < listIds.size() - 1; i++) {
            assertThat("Element at index " + i + " should be <= next element",
                    listIds.get(i), lessThanOrEqualTo(listIds.get(i + 1)));
        }
    }

}
