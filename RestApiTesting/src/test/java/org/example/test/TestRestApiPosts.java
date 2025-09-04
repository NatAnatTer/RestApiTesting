package org.example.test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.api.PostsApi;
import org.example.model.PostModel;
import org.example.object.ConfigTestObject;
import org.example.object.Endpoints;
import org.example.object.PostModelDetailResponseObject;
import org.example.specification.Specifications;
import org.example.util.LoggerUtil;
import org.example.util.ParseDataUtil;
import org.example.util.PostUtil;
import org.example.util.TestInvokedMethodListenerUtil;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static org.hamcrest.Matchers.*;

@Listeners(TestInvokedMethodListenerUtil.class)
@Test
public class TestRestApiPosts extends BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(TestRestApiPosts.class);
    private final ObjectMapper objectMapper = new ObjectMapper();
    private final ConfigTestObject configTestObject = ParseDataUtil.getConfigTestObject();
    private final PostsApi postsApi = new PostsApi();

    @Test
    public void testGetAllPosts() {
        logger.info("Шаг 1. Проверка получения всех сообщений");
        PostModelDetailResponseObject listPosts = postsApi.getAllPosts();
        Assert.assertEquals(listPosts.getStatusCode(), HttpStatus.SC_OK, "Http status is different from test");
        Assert.assertEquals(postsApi.getAllPosts().getContentType(), ContentType.JSON.withCharset("utf-8"), "Http status is different from test");
        Assert.assertTrue(PostUtil.checkIfListElementsInOrder(listPosts.getPostModel()), "Коллекция не отсортирована");

    }

    @Test
    public void testGetExistPostById() {
        logger.info("Шаг 2. Проверка получения сообщений по существующему id");
        int id = configTestObject.getPostIdsDetail().getId();
        PostModelDetailResponseObject post = postsApi.getPostById(id);
        Assert.assertEquals(post.getPostModel().get(0).getUserId(), configTestObject.getPostIdsDetail().getUserId(), "users not equals");
        Assert.assertEquals(post.getStatusCode(), (HttpStatus.SC_OK), "Http status is different from test");
        Assert.assertNotNull(post.getPostModel().get(0).getBody(), "body not null");
        Assert.assertNotNull(post.getPostModel().get(0).getTitle(), "title not null");
    }

    @Test
    public void testGetNonExistPostById() {
        logger.info("Шаг 3. Проверка получения сообщений по несуществующему id");
        int id = configTestObject.getIdNonExistPost();
        PostModelDetailResponseObject post = postsApi.getPostById(id);
        Assert.assertEquals(post.getStatusCode(), (HttpStatus.SC_NOT_FOUND), "Http status is different from test");
        Assert.assertEquals(post.getResponseBody(), "{}", "not null");
    }

//    @DataProvider(name = "testPOSTPostData")
//    public Object[][] getPostData() {
//        logger.info("Генерируем объект PostModel для запуска тестов");
//        Object[][] data = new Object[1][1];
//        data[0][0] = PostUtil.generateObject(1);
//        return data;
//    }

    @Test
    public void testPOSTPostData(){
        logger.info("Шаг 4. Проверка создания пользователя");
        PostModel newPost = postsApi.createPost();
        PostModelDetailResponseObject createdPost = postsApi.postPosts(newPost);
        logger.info("Сравниваем объект который был отправлен и который вернулся в ответ");
        Assert.assertEquals(newPost, createdPost.getPostModel().get(0), "Posts not equals");

    }
}

