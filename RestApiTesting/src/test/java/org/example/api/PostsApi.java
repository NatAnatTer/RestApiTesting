package org.example.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.model.PostModel;
import org.example.model.UserModel;
import org.example.object.Endpoints;
import org.example.object.PostIdsDetail;
import org.example.object.PostModelDetailResponseObject;
import org.example.util.LoggerUtil;
import org.slf4j.Logger;

import java.util.Collections;
import java.util.List;

import static io.restassured.RestAssured.given;

public class PostsApi extends BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(PostsApi.class);
    private final String endpoint = Endpoints.POSTS_ENDPOINTS.getDescription();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public List<PostModel> getAllPosts() {
        logger.info("Отправляем Get запрос");
        return get(endpoint)
                .then()
                .statusCode(HttpStatus.SC_OK)
                .contentType(ContentType.JSON)
                .extract()
      //          .response();
       // return new List<PostModelDetailResponseObject(response.contentType(), response.statusCode(), response.as(PostModel.class));
                .body()
                .jsonPath()
                .getList("", PostModel.class);

        //List<User> usersList = response.jsonPath().getList("", User.class);
    }

    public PostModelDetailResponseObject getPostById(int id) {
        logger.info("Отправляем Get запрос");
        String endpointId = String.format("%s/%d", endpoint, id);
//return null;
     Response response = get(endpointId)
                .then()
           //     .statusCode(HttpStatus.SC_OK)
               // .contentType(ContentType.JSON)
                .extract()
                .response();
        return new PostModelDetailResponseObject(response.contentType(), response.statusCode(), response.as(PostModel.class), response.getBody().asString());
              //  .body()
               // .jsonPath()
            //    .as(PostModel.class);
    }

//    public PostModelDetailResponseObject getPostByIdExperiment(int id) {
//        logger.info("Отправляем Get запрос");
//        String endpointId = String.format("%s/%d", endpoint, id);
////return null;
// Response response = get(endpointId)
//                .then()
//                //     .statusCode(HttpStatus.SC_OK)
//               // .contentType(ContentType.JSON)
//                .extract()
//                .response();
//        return new PostModelDetailResponseObject(response.contentType(), response.statusCode(), response.as(PostModel.class));
  //  }

//    public ValidatableResponse getAllPosts() {
//        logger.info("Отправляем Get запрос");
//
//        return get(endpoint)
//                .then()
//                .statusCode(HttpStatus.SC_OK)
//                .contentType(ContentType.JSON);
//        .extract()
//                .body()
//                .jsonPath()
//                .getList("", UserModel.class);
//    }

    public ValidatableResponse postPosts(PostModel postModel) {
        logger.info("Отправляем POST запрос");
        String requestBody = getRequestBody(postModel);
        return given()
                .log()
                .all()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .statusCode(HttpStatus.SC_CREATED);
    }

    private String getRequestBody(PostModel postModel) {
        String requestBody = null;
        try {
            logger.info("Создание JSON объекта для отправки");
            return requestBody = objectMapper.writeValueAsString(postModel);
        } catch (JsonProcessingException e) {
            logger.error("Ошибка при создании JSON объекта PostModel: %s%n", e);
            System.out.printf("Ошибка при создании JSON объекта PostModel: %s%n", e);
            throw new IllegalArgumentException(e);
        }
    }
}
