package org.example.apiTests;

import io.restassured.RestAssured;
import org.example.util.ParseDataUtil;
import org.testng.annotations.BeforeTest;

public abstract class BaseTest {
    protected BaseTest() {
    }

    @BeforeTest
    public void setup() {
        RestAssured.baseURI = ParseDataUtil.getConfigTestObject().getUrl();
    }
}
