package org.example.specification;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.example.util.LoggerUtil;
import org.slf4j.Logger;

import static io.restassured.RestAssured.given;

public class Specifications {
    private static final Logger logger = LoggerUtil.getLogger(Specifications.class);
    public static ValidatableResponse requestSpecificationGet(String endpoint, int statusCode, ContentType contentType) {
//        logger.info("Отправляем Get запрос");
//        return
//                given()
//                        .log()
//                        .all()
//                        .when()
//                        .get(endpoint)
//                        .then()
//                        .statusCode(statusCode)
//                        .contentType(contentType);
        return null;
    }

    public static ValidatableResponse requestSpecificationPost(String endpoint, int statusCode, ContentType contentType, String requestBody) {
        logger.info("Отправляем POST запрос");
//        return given()
//                .log()
//                .all()
//                .contentType(contentType)
//                .body(requestBody)
//                .when()
//                .post(endpoint)
//                .then()
//                .statusCode(statusCode);
        return null;
    }
}
