package org.example.test;

import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.api.PostsApi;
import org.example.model.PostModel;
import org.example.object.ConfigTestObject;
import org.example.object.PostModelDetailObject;
import org.example.util.LoggerUtil;
import org.example.util.ParseDataUtil;
import org.example.util.PostUtil;
import org.example.util.TestInvokedMethodListenerUtil;
import org.slf4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(TestInvokedMethodListenerUtil.class)
@Test
public class TestRestApiPosts extends BaseTest {
    private static final Logger logger = LoggerUtil.getLogger(TestRestApiPosts.class);
    private final ConfigTestObject configTestObject = ParseDataUtil.getConfigTestObject();
    private final PostsApi postsApi = new PostsApi();

    @Test
    public void testGetAllPosts() {
        logger.info("Шаг 1. Проверка получения всех сообщений");
        PostModelDetailObject listPosts = postsApi.getAllPosts();
        logger.info("Проверка: Код состояния 200");
        Assert.assertEquals(listPosts.getStatusCode(), HttpStatus.SC_OK, "Http status не совпадает с ожидаемым");
        logger.info("Проверка: Список в теле ответа — json");
        Assert.assertEquals(postsApi.getAllPosts().getContentType(), ContentType.JSON.withCharset("utf-8"), "Список в теле ответа не JSON");
        logger.info("Проверка: Сообщения сортируются по возрастанию");
        Assert.assertTrue(PostUtil.checkIfListElementsInOrder(listPosts.getPostModel()), "Коллекция не отсортирована");
    }

    @Test
    public void testGetExistPostById() {
        logger.info("Шаг 2. Проверка получения сообщений по существующему id");
        int id = configTestObject.getPostIdsDetail().getId();
        PostModelDetailObject post = postsApi.getPostById(id);
        logger.info("Проверка: Код состояния 200");
        Assert.assertEquals(post.getStatusCode(), (HttpStatus.SC_OK), "Http status не совпадает с ожидаемым");
        logger.info("Проверка: сравниваем Id поста с тестовыми данными");
        Assert.assertEquals(post.getPostModel().get(0).getId(), id, "Полученный id не совпадает с тестовым");
        logger.info("Проверка: сравниваем userId с тестовыми данными");
        Assert.assertEquals(post.getPostModel().get(0).getUserId(), configTestObject.getPostIdsDetail().getUserId(), "Полученный id не совпадает с тестовым");
        logger.info("Проверка: поле body не пустое");
        Assert.assertNotNull(post.getPostModel().get(0).getBody(), "Поле body пустое");
        logger.info("Проверка: поле title не пустое");
        Assert.assertNotNull(post.getPostModel().get(0).getTitle(), "Поле title пустое");
    }

    @Test
    public void testGetNonExistPostById() {
        logger.info("Шаг 3. Проверка получения сообщений по несуществующему id");
        int id = configTestObject.getIdNonExistPost();
        PostModelDetailObject post = postsApi.getPostById(id);
        logger.info("Проверка: Код состояния 404");
        Assert.assertEquals(post.getStatusCode(), (HttpStatus.SC_NOT_FOUND), "Http status не совпадает с ожидаемым");
        logger.info("Проверка: Тело ответа пустое");
        Assert.assertEquals(post.getResponseBody(), "{}", "Тело ответа не пустое");
    }

    @Test
    public void testPOSTPostData() {
        logger.info("Шаг 4. Проверка создания пользователя");
        PostModel newPost = postsApi.createPost();
        PostModelDetailObject createdPost = postsApi.postPosts(newPost);
        logger.info("Проверяем статус ответа");
        Assert.assertEquals(createdPost.getStatusCode(), (HttpStatus.SC_CREATED), "Http status не совпадает с ожтдаемым");
        logger.info("Сравниваем объект который был отправлен и который вернулся в ответ");
        Assert.assertEquals(createdPost.getPostModel().get(0), newPost, "Заголовок, тело, идентафикатор пользователя не совпадают с запросом");
        logger.info("Проверяем что в ответе id поста присутствует");
        Assert.assertNotNull(createdPost.getPostModel().get(0).getId(), "id поста в ответе присутствует");
    }
}

