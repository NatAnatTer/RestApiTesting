package org.example.api;

import io.restassured.response.Response;
import org.example.model.UserModel;
import org.example.object.ApiResponse;
import org.example.object.Endpoints;
import org.example.util.LoggerUtil;
import org.slf4j.Logger;

import java.util.Collections;

public class UserApi extends BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(UserApi.class);
    private final String endpoint = Endpoints.USERS_ENDPOINTS.getDescription();

    public ApiResponse<UserModel> getAllUsers() {
        logger.info("Отправляем Get запросдля получения списка всех пользователей");
        Response response = get(endpoint)
                .then()
                .extract()
                .response();
     return new ApiResponse<>(response.contentType(), response.statusCode(), response.jsonPath().getList("", UserModel.class), response.getBody().asString());
    }

    public ApiResponse<UserModel> getUserById(int id) {
        logger.info("Отправляем Get запрос для получения пользователя по его id");
        String endpointId = String.format("%s/%d", endpoint, id);
        Response response = get(endpointId)
                .then()
                .extract()
                .response();
        return new ApiResponse<>(response.contentType(), response.statusCode(), Collections.singletonList(response.as(UserModel.class)), response.getBody().asString());
    }
}
