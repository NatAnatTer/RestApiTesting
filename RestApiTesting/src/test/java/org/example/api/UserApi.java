package org.example.api;

import io.restassured.response.Response;
import org.example.model.UserModel;
import org.example.object.Endpoints;
import org.example.object.UserModelDetailObject;
import org.example.util.LoggerUtil;
import org.slf4j.Logger;

import java.util.Collections;

public class UserApi extends BaseApi {
    private static final Logger logger = LoggerUtil.getLogger(UserApi.class);
    private final String endpoint = Endpoints.USERS_ENDPOINTS.getDescription();

    public UserModelDetailObject getAllUsers() {
        logger.info("Отправляем Get запросдля получения списка всех пользователей");
        Response response = get(endpoint)
                .then()
                .extract()
                .response();
        return new UserModelDetailObject(
                response.statusCode(), response.contentType(), response.jsonPath().getList("", UserModel.class));
    }

    public UserModelDetailObject getUserById(int id) {
        logger.info("Отправляем Get запрос для получения пользователя по его id");
        String endpointId = String.format("%s/%d", endpoint, id);
        Response response = get(endpointId)
                .then()
                .extract()
                .response();
        return new UserModelDetailObject(
                response.statusCode(), response.contentType(), Collections.singletonList(response.as(UserModel.class)));
    }
}
