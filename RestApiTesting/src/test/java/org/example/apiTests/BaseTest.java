package org.example.apiTests;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;

public abstract class BaseTest {
    @BeforeMethod
    public void setup() {
        RestAssured.baseURI = "";
        RestAssured.port = 443;
    }
}
