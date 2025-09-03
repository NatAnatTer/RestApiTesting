package org.example.test;

import io.restassured.RestAssured;
import org.example.util.LoggerUtil;
import org.example.util.ParseDataUtil;
import org.slf4j.Logger;
import org.testng.annotations.BeforeTest;

public abstract class BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(RestApiTest.class);

    protected BaseTest() {
    }

    @BeforeTest
    public void setup() {
        logger.info("Инициализируем настройку baseURI и передаем значение из тестовых данных");
        RestAssured.baseURI = ParseDataUtil.getConfigTestObject().getUrl();
    }
}
