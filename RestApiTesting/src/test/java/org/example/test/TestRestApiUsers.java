package org.example.test;

import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.model.UserModel;
import org.example.object.Endpoints;
import org.example.specification.Specifications;
import org.example.util.LoggerUtil;
import org.example.util.ParseDataUtil;
import org.example.util.TestInvokedMethodListenerUtil;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import java.util.List;

@Listeners(TestInvokedMethodListenerUtil.class)
@Test
public class TestRestApiUsers extends BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(TestRestApiUsers.class);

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
