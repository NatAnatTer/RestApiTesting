package org.example.apiTests;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.restassured.http.ContentType;
import org.apache.http.HttpStatus;
import org.example.model.PostModel;
import org.example.model.UserModel;
import org.example.objects.Endpoints;
import org.example.objects.PostIdsDetail;
import org.example.specifications.Specifications;
import org.example.util.ParseDataUtil;
import org.example.util.PostUtil;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.List;

import static org.hamcrest.Matchers.*;

@Test
public class RestApiTest extends BaseTest {
    ObjectMapper objectMapper = new ObjectMapper();

    @Test
    public void testGetAllPosts() {
//        List<Integer> listIds = given()
//                .when()
//                .get(Endpoints.POSTS_ENDPOINTS.getDescription())
//                .then()
//                .statusCode(HttpStatus.SC_OK)
//                .contentType(ContentType.JSON)
//                // .body("size()", greaterThan(0))
//                .extract()
//                .path("id");
        List<Integer> listIds = Specifications.requestSpecificationGet(Endpoints.POSTS_ENDPOINTS.getDescription(), HttpStatus.SC_OK, ContentType.JSON)
                .extract()
                .path("id");
PostUtil.checkIfListElementsInOrder(listIds);
//        for (int i = 0; i < listIds.size() - 1; i++) {
//            assertThat("Element at index " + i + " should be <= next element",
//                    listIds.get(i), lessThanOrEqualTo(listIds.get(i + 1)));
//        }
    }

    @DataProvider(name = "posts")
    public Object[][] getData() {
        //logger.info("Получаем массив объектов Person для запуска тестов");
        List<PostIdsDetail> listPostData = ParseDataUtil.getConfigTestObject().getPostIdsDetail();
        int lengthArray = listPostData.size();
        Object[][] data = new Object[lengthArray][1];
        for (int i = 0; i < lengthArray; i++) {
            int j = 0;
            data[i][j] = listPostData.get(i);
        }
        return data;
    }

    @Test(dataProvider = "posts")
    public void testGetPostById(PostIdsDetail postIdsDetail) {
        Specifications
                .requestSpecificationGet(String.format("%s/%d", Endpoints.POSTS_ENDPOINTS.getDescription(), postIdsDetail.getPostModel().getId()), postIdsDetail.getStatusCode(), ContentType.JSON)
                .body("title", equalTo(postIdsDetail.getPostModel().getTitle()));

//        given()
//                .when()
//                .get(String.format("%s/%d", Endpoints.POSTS_ENDPOINTS.getDescription(), postIdsDetail.getPostModel().getId()))
//                .then()
//                .statusCode(postIdsDetail.getStatusCode())
//                .contentType(ContentType.JSON)
//                .body("title", equalTo(postIdsDetail.getPostModel().getTitle()));
    }

    @DataProvider(name = "postGenerated")
    public Object[][] getPostData() {
        //logger.info("Получаем массив объектов Person для запуска тестов");
        Object[][] data = new Object[1][1];
            data[0][0] = PostUtil.generateObject(1);
        return data;
    }
    @Test(dataProvider = "postGenerated")
    public void testPostUser(PostModel postModel) throws JsonProcessingException {
        String requestBody = objectMapper.writeValueAsString(postModel);
        Specifications.requestSpecificationPost(Endpoints.POSTS_ENDPOINTS.getDescription(), HttpStatus.SC_CREATED, ContentType.JSON, requestBody)
                .body("userId", equalTo(postModel.getUserId()))
                .body("title", equalTo(postModel.getTitle()))
                .body("body", equalTo(postModel.getBody()))
                .body("id", notNullValue());

//        given()
//                .contentType(ContentType.JSON)
//                .body(requestBody)
//                .when()
//                .post(Endpoints.POSTS_ENDPOINTS.getDescription())
//                .then()
//                .statusCode(HttpStatus.SC_CREATED)
//                .body("userId", equalTo("1"))
//                .body("title", equalTo("abracadabra"))
//                .body("body", equalTo("abr"))
//                .body("id", notNullValue());
    }


    @Test
    public void testGetAllUsers() {

        List<UserModel> listUsers = Specifications.requestSpecificationGet(Endpoints.USERS_ENDPOINTS.getDescription(), HttpStatus.SC_OK, ContentType.JSON)
                .extract()
                .body()
                .jsonPath()
                .getList("", UserModel.class);

//        List<UserModel> listUsers = given()
//                .when()
//                .get(Endpoints.USERS_ENDPOINTS.getDescription())
//                .then()
//                .statusCode(HttpStatus.SC_OK)
//                .contentType(ContentType.JSON)
//                .extract()
//                .body()
//                .jsonPath()
//                .getList("", UserModel.class);
        UserModel userTest = ParseDataUtil.getConfigTestObject().getUserModel();
        Assert.assertTrue(listUsers.contains(userTest));
    }

    @Test
    public void testGetUserById() {
        UserModel user = Specifications.requestSpecificationGet(String.format("%s/%d", Endpoints.USERS_ENDPOINTS.getDescription(), ParseDataUtil.getConfigTestObject().getUserModel().getId()), HttpStatus.SC_OK, ContentType.JSON)
                .extract()
                .as(UserModel.class);
//        UserModel user = given()
//                .when()
//                .get(String.format("%s/%d", Endpoints.USERS_ENDPOINTS.getDescription(), ParseDataUtil.getConfigTestObject().getUserModel().getId()))
//                .then()
//                .statusCode(HttpStatus.SC_OK)
//                .contentType(ContentType.JSON)
//                .extract()
//                .as(UserModel.class);
        UserModel userTest = ParseDataUtil.getConfigTestObject().getUserModel();
        Assert.assertEquals(userTest, user);
    }

}

