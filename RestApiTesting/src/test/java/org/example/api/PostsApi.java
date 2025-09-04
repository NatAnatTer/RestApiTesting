package org.example.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.apache.http.HttpStatus;
import org.example.model.PostModel;
import org.example.object.Endpoints;
import org.example.object.PostModelDetailObject;
import org.example.util.LoggerUtil;
import org.example.util.PostUtil;
import org.slf4j.Logger;

import java.util.*;

import static io.restassured.RestAssured.given;

public class PostsApi extends BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(PostsApi.class);
    private final String endpoint = Endpoints.POSTS_ENDPOINTS.getDescription();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public PostModelDetailObject getAllPosts() {
        logger.info("Отправляем Get запрос");
        Response response = get(endpoint)
                .then()
                .extract()
                .response();
        PostModelDetailObject list = new PostModelDetailObject(response.contentType(),
                response.statusCode(), response.jsonPath().getList("", PostModel.class), response.getBody().asString());
        return list;
    }

    public PostModelDetailObject getPostById(int id) {
        logger.info("Отправляем Get запрос");
        String endpointId = String.format("%s/%d", endpoint, id);
        Response response = get(endpointId)
                .then()
                .extract()
                .response();
        return new PostModelDetailObject(response.contentType(), response.statusCode(), Collections.singletonList(response.as(PostModel.class)), response.getBody().asString());
    }

    public PostModelDetailObject postPosts(PostModel postModel) {
        logger.info("Отправляем POST запрос");
        String requestBody = null;
        try {
            logger.info("Создание JSON объекта для отправки");
            requestBody = objectMapper.writeValueAsString(postModel);
        } catch (JsonProcessingException e) {
            logger.error("Ошибка при создании JSON объекта PostModel: %s%n", e);
            System.out.printf("Ошибка при создании JSON объекта PostModel: %s%n", e);
            throw new IllegalArgumentException(e);
        }
        Response response = given()
                .log()
                .all()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .statusCode(HttpStatus.SC_CREATED)
                .extract()
                .response();
        return new PostModelDetailObject(response.contentType(), response.statusCode(), Collections.singletonList(response.as(PostModel.class)), response.getBody().asString());
    }

    public PostModel createPost() {
        return PostUtil.generateObject(1);
    }
}
