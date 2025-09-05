package org.example.api;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.example.model.PostModel;
import org.example.object.ApiResponse;
import org.example.object.Endpoints;
import org.example.util.LoggerUtil;
import org.example.util.PostUtil;
import org.slf4j.Logger;

import java.util.*;

public class PostsApi extends BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(PostsApi.class);
    private final String endpoint = Endpoints.POSTS_ENDPOINTS.getDescription();
    private final ObjectMapper objectMapper = new ObjectMapper();

    public ApiResponse<PostModel> getAllPosts() {
        logger.info("Отправляем Get запрос для получения всех posts");
        Response response = get(endpoint)
                .then()
                .extract()
                .response();
      return   new ApiResponse<>(response.contentType(),
                response.statusCode(), response.jsonPath().getList("", PostModel.class), response.getBody().asString());
    }

    public ApiResponse<PostModel> getPostById(int id) {
        logger.info("Отправляем Get запрос для получения post по его id");
        String endpointId = String.format("%s/%d", endpoint, id);
        Response response = get(endpointId)
                .then()
                .extract()
                .response();
     return    new ApiResponse<>(response.contentType(),
                response.statusCode(), Collections.singletonList(response.as(PostModel.class)), response.getBody().asString());
    }

    public ApiResponse<PostModel> postPosts(PostModel postModel) throws JsonProcessingException {
        logger.info("Отправляем POST запрос для создания post");
        String requestBody;

            logger.info("Создание JSON объекта для отправки");
            requestBody = objectMapper.writeValueAsString(postModel);
        Response response = post(endpoint, requestBody, ContentType.JSON)
                .then()
                .extract()
                .response();
       return new ApiResponse<>(response.contentType(),
                response.statusCode(), Collections.singletonList(response.as(PostModel.class)), response.getBody().asString());
    }

    public PostModel createPost(int userId, int titleCountChar, int bodyCountChar) {
        return PostUtil.generateObject(userId, titleCountChar, bodyCountChar);
    }
}
