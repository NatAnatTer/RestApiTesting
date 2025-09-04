package org.example.api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.util.LoggerUtil;
import org.slf4j.Logger;

import static io.restassured.RestAssured.given;

public abstract class BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(BaseApi.class);

    public Response get(String endpoint) {
        logger.info("Выполняется get запрос");
        return given()
                .log()
                .all()
                .when()
                .get(endpoint);
    }

    public Response post(String endpoint, String requestBody, ContentType contentType) {
        logger.info("Выполняется post запрос");
        return given()
                .log()
                .all()
                .contentType(contentType)
                .body(requestBody)
                .when()
                .post(endpoint);
    }
}
