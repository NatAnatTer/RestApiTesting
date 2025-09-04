package org.example.test;

import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.api.UserApi;
import org.example.model.UserModel;
import org.example.object.UserModelDetailObject;
import org.example.util.LoggerUtil;
import org.example.util.ParseDataUtil;
import org.example.util.TestInvokedMethodListenerUtil;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestInvokedMethodListenerUtil.class)
@Test
public class TestRestApiUsers extends BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(TestRestApiUsers.class);
    private final UserApi userApi = new UserApi();

    @Test
    public void testGetAllUsers() {
        logger.info("Шаг 5. Проверка получения всех пользователей");
        UserModelDetailObject listUser = userApi.getAllUsers();
        logger.info("Проверка: код состояния 200");
        Assert.assertEquals(listUser.getStatusCode(), HttpStatus.SC_OK, "Http status is different from test");
        logger.info("Список в теле ответа — json.");
        Assert.assertEquals(listUser.getContentType(), ContentType.JSON.withCharset("utf-8"), "Http status is different from test");
        logger.info("получаем информацию о пользователе из тестовых данных");
        UserModel userTest = ParseDataUtil.getConfigTestObject().getUserModel();
        logger.info("Проверка: полученный список создержит тестовый объект");
        Assert.assertTrue(listUser.getUserModels().contains(userTest), "notContains");
    }

    @Test
    public void testGetUserById() {
        logger.info("Шаг 6. Проверка получения пользователя по id");
        UserModelDetailObject user = userApi.getUserById(ParseDataUtil.getConfigTestObject().getUserModel().getId());
        logger.info("получаем информацию о пользователе из тестовых данных");
        UserModel userTest = ParseDataUtil.getConfigTestObject().getUserModel();
        logger.info("Проверка: код состояния 200");
        Assert.assertEquals(user.getStatusCode(), HttpStatus.SC_OK, "Http status is different from test");
        logger.info("Проверка: запрос вернул тестового вполльзователя");
        Assert.assertEquals(userTest, user.getUserModels().get(0), "not equals");
    }
}
