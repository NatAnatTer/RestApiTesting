package org.example.test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.model.PostModel;
import org.example.model.UserModel;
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
public class RestApiTest extends BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(RestApiTest.class);
    ObjectMapper objectMapper = new ObjectMapper();

    @Test
    public void testGetAllPosts() {
        logger.info("Шаг 1. Проверка получения всех сообщений");
        List<Integer> listIds = Specifications.requestSpecificationGet(Endpoints.POSTS_ENDPOINTS.getDescription(), HttpStatus.SC_OK, ContentType.JSON)
                .extract()
                .path("id");
        PostUtil.checkIfListElementsInOrder(listIds);
    }

    @DataProvider(name = "posts")
    public Object[][] getData() {
        logger.info("Получаем лист объектов PostIdsDetail для запуска тестов");
        List<PostIdsDetail> listPostData = ParseDataUtil.getConfigTestObject().getPostIdsDetail();
        int lengthArray = listPostData.size();
        Object[][] data = new Object[lengthArray][1];
        for (int i = 0; i < lengthArray; i++) {
            int j = 0;
            data[i][j] = listPostData.get(i);
        }
        return data;
    }

    @Test(dataProvider = "posts")
    public void testGetPostById(PostIdsDetail postIdsDetail) {
        logger.info("Шаг 2 и 3. Проверка получения сообщений по id");
        Specifications
                .requestSpecificationGet(String.format("%s/%d", Endpoints.POSTS_ENDPOINTS.getDescription(), postIdsDetail.getPostModel().getId()), postIdsDetail.getStatusCode(), ContentType.JSON)
                .body("title", equalTo(postIdsDetail.getPostModel().getTitle()));
    }

    @DataProvider(name = "postGenerated")
    public Object[][] getPostData() {
        logger.info("Генерируем объект PostModel для запуска тестов");
        Object[][] data = new Object[1][1];
        data[0][0] = PostUtil.generateObject(1);
        return data;
    }

    @Test(dataProvider = "postGenerated")
    public void testPOSTUser(PostModel postModel)  {
        logger.info("Шаг 4. Проверка создания пользователя");
        String requestBody = null;
        try {
            logger.info("Создание JSON объекта для отправки");
            requestBody = objectMapper.writeValueAsString(postModel);
        }catch (JsonProcessingException e){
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

    @Test
    public void testGetAllUsers() {
        logger.info("Шаг 5. Проверка получения всех пользователей");
        List<UserModel> listUsers = Specifications.requestSpecificationGet(Endpoints.USERS_ENDPOINTS.getDescription(), HttpStatus.SC_OK, ContentType.JSON)
                .extract()
                .body()
                .jsonPath()
                .getList("", UserModel.class);
        UserModel userTest = ParseDataUtil.getConfigTestObject().getUserModel();
        logger.info("Проверка: полученный список создержит тестовый объект");
        Assert.assertTrue(listUsers.contains(userTest));
    }

    @Test
    public void testGetUserById() {
        logger.info("Шаг 6. Проверка получения пользователя по id");
        UserModel user = Specifications.requestSpecificationGet(String.format("%s/%d", Endpoints.USERS_ENDPOINTS.getDescription(), ParseDataUtil.getConfigTestObject().getUserModel().getId()), HttpStatus.SC_OK, ContentType.JSON)
                .extract()
                .as(UserModel.class);
        UserModel userTest = ParseDataUtil.getConfigTestObject().getUserModel();
        logger.info("Проверка: запрос вернул тестового вполльзователя");
        Assert.assertEquals(userTest, user);
    }
}

