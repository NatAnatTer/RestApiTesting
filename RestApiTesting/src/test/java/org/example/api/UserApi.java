package org.example.api;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.model.UserModel;
import org.example.object.Endpoints;
import org.example.util.LoggerUtil;
import org.slf4j.Logger;

import static io.restassured.RestAssured.given;

public class UserApi extends BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(UserApi.class);
    private final String endpoint = Endpoints.USERS_ENDPOINTS.getDescription();

    public ValidatableResponse getAllUsers() {
        logger.info("Отправляем Get запрос");
        return
                given()
                        .log()
                        .all()
                        .when()
                        .get(endpoint)
                        .then()
                        .statusCode(HttpStatus.SC_OK)
                        .contentType(ContentType.JSON);
    }

//    public ValidatableResponse postUser(UserModel userModel) {
//        logger.info("Отправляем POST запрос");
//        String requestBody = getRequestBody(userModel);
//        return given()
//                .log()
//                .all()
//                .contentType(ContentType.JSON)
//                .body(requestBody)
//                .when()
//                .post(endpoint)
//                .then()
//                .statusCode(HttpStatus.SC_CREATED);
//    }
}
