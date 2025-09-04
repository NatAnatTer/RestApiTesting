package org.example.test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.api.PostsApi;
import org.example.model.PostModel;
import org.example.object.ConfigTestObject;
import org.example.object.Endpoints;
import org.example.object.PostIdsDetail;
import org.example.specification.Specifications;
import org.example.util.LoggerUtil;
import org.example.util.ParseDataUtil;
import org.example.util.PostUtil;
import org.example.util.TestInvokedMethodListenerUtil;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.List;

import static org.hamcrest.Matchers.*;

@Listeners(TestInvokedMethodListenerUtil.class)
@Test
public class TestRestApiPosts extends BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(TestRestApiPosts.class);
    ObjectMapper objectMapper = new ObjectMapper();
    private final ConfigTestObject configTestObject = ParseDataUtil.getConfigTestObject();
    private final PostsApi postsApi = new PostsApi();

    @Test
    public void testGetAllPosts() {
        logger.info("Шаг 1. Проверка получения всех сообщений");
        Assert.assertTrue(PostUtil.checkIfListElementsInOrder(postsApi.getAllPosts()), "Коллекция не отсортирована");
    }

//    @DataProvider(name = "posts")
//    public Object[][] getData() {
//        logger.info("Получаем лист объектов PostIdsDetail для запуска тестов");
//        List<PostIdsDetail> listPostData = ParseDataUtil.getConfigTestObject().getPostIdsDetail();
//        int lengthArray = listPostData.size();
//        Object[][] data = new Object[lengthArray][1];
//        for (int i = 0; i < lengthArray; i++) {
//            int j = 0;
//            data[i][j] = listPostData.get(i);
//        }
//        return data;
//    }

    @Test
    public void testGetExistPostById() {
        logger.info("Шаг 2 и 3. Проверка получения сообщений по id");
        int id = configTestObject.getPostIdsDetail().getId();
        PostModel post = postsApi.getPostById(id);
        Assert.assertEquals(post.getUserId(), configTestObject.getPostIdsDetail().getUserId(), "not equals");
//        Specifications
//                .requestSpecificationGet(String.format("%s/%d", Endpoints.POSTS_ENDPOINTS.getDescription(), postIdsDetail.getPostModel().getId()), postIdsDetail.getStatusCode(), ContentType.JSON)
//                .body("title", equalTo(postIdsDetail.getPostModel().getTitle()));
    }

     @Test
    public void testGetNonExistPostById() {
        int id = configTestObject.getIdNonExistPost();
        PostModel post = postsApi.getPostById(id);
        Assert.assertNull(post.getBody(),"not null");
//        logger.info("Шаг 2 и 3. Проверка получения сообщений по id");
//        Specifications
//                .requestSpecificationGet(String.format("%s/%d", Endpoints.POSTS_ENDPOINTS.getDescription(), postIdsDetail.getPostModel().getId()), postIdsDetail.getStatusCode(), ContentType.JSON)
//                .body("title", equalTo(postIdsDetail.getPostModel().getTitle()));
    }

    @DataProvider(name = "testPOSTPostData")
    public Object[][] getPostData() {
        logger.info("Генерируем объект PostModel для запуска тестов");
        Object[][] data = new Object[1][1];
        data[0][0] = PostUtil.generateObject(1);
        return data;
    }

    @Test(dataProvider = "testPOSTPostData")
    public void testPOSTPostData(PostModel postModel) {
        logger.info("Шаг 4. Проверка создания пользователя");
        String requestBody = null;
        try {
            logger.info("Создание JSON объекта для отправки");
            requestBody = objectMapper.writeValueAsString(postModel);
        } catch (JsonProcessingException e) {
            logger.error("Ошибка при создании JSON объекта PostModel: %s%n", e);
            System.out.printf("Ошибка при создании JSON объекта PostModel: %s%n", e);
        }
        logger.info("Сравниваем объект который был отправлен и который вернулся в ответ");
        Specifications.requestSpecificationPost(Endpoints.POSTS_ENDPOINTS.getDescription(), HttpStatus.SC_CREATED, ContentType.JSON, requestBody)
                .body("userId", equalTo(postModel.getUserId()))
                .body("title", equalTo(postModel.getTitle()))
                .body("body", equalTo(postModel.getBody()))
                .body("id", notNullValue());
    }
}

