package org.example.apiTests;

import io.restassured.http.ContentType;
import org.example.model.UserModel;
import org.example.objects.Endpoints;
import org.example.objects.PostIdsDetail;
import org.example.util.ParseDataUtil;
import org.testng.annotations.Test;

import java.util.List;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

@Test
public class RestApiTest extends BaseTest {

    @Test
    public void testGetAllPosts() {
        List<Integer> listIds = given()
                .when()
                .get(Endpoints.POSTS_ENDPOINTS.getDescription())
                .then()
                .statusCode(ParseDataUtil.getConfigTestObject().getSuccessStatus())
                .contentType(ContentType.JSON)
                // .body("size()", greaterThan(0))
                .extract()
                .path("id");

        for (int i = 0; i < listIds.size() - 1; i++) {
            assertThat("Element at index " + i + " should be <= next element",
                    listIds.get(i), lessThanOrEqualTo(listIds.get(i + 1)));
        }
    }

    @Test
    public void testGetPostById() {
        List<PostIdsDetail> listPostData = ParseDataUtil.getConfigTestObject().getPostIdsDetail();
        for (PostIdsDetail p : listPostData) {
            given()
                    .when()
                    .get(String.format("%s/%d", Endpoints.POSTS_ENDPOINTS.getDescription(), p.postModel().id()))
                    .then()
                    .statusCode(p.statusCode())
                    .contentType(ContentType.JSON)
                    .body("title", equalTo(p.postModel().title()));
        }
    }

    @Test
    public void testPostUser() {
        String requestBody = """
                {
                  "userId": "1",
                  "title": "abracadabra",
                  "body": "abr"
                }""";

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post(Endpoints.POSTS_ENDPOINTS.getDescription())
                .then()
                .statusCode(201)
                .body("userId", equalTo("1"))
                .body("title", equalTo("abracadabra"))
                .body("body", equalTo("abr"))
                .body("id", notNullValue());
    }




    @Test
    public void testGetAllUsers() {

//        List<UserModel> listUsers = given()
//                .when()
//                .get(Endpoints.USERS_ENDPOINTS.getDescription())
//                .then()
//                .statusCode(ParseDataUtil.getConfigTestObject().getSuccessStatus())
//                .contentType(ContentType.JSON)
//                .body("size()", greaterThan(0))
//                .extract()
//                .path("id");

        List<UserModel> listUsers = given()
                .when()
                .get(Endpoints.USERS_ENDPOINTS.getDescription())
                .then()
                .statusCode(ParseDataUtil.getConfigTestObject().getSuccessStatus())
                .contentType(ContentType.JSON)
                .extract()
                .body()
                .jsonPath()
                .getList("", UserModel.class);

        for (int i = 0; i < listUsers.size() - 1; i++) {
            System.out.println(listUsers.get(i).toString());
        }
//            assertThat("Element at index " + i + " should be <= next element",
//                    listIds.get(i), lessThanOrEqualTo(listIds.get(i + 1)));
//        }
    }


}


/*
  name: Chelsey Dietrich
  username: Kamren
  email: Lucio_Hettinger@annie.ca
  address:
  street: Skiles Walks
  suite: Suite 351
  city: Roscoeview
  zipcode: 33263
  geo:
  lat: -31.8129
  lng": "62.5342"
  phone: (254)954-1289,
  website: demarco.info
  company:
  name: Keebler LLC,
  catchPhrase: User-centric fault-tolerant solution
  bs: revolutionize end-to-end systems
 */

//  private static final String BASE_URL = ;

//  @BeforeClass
//    public void setUp() {
//        // Настройка базового URL для всех запросов
//     //   RestAssured.baseURI = BASE_URL;
//
//        // Создание тестового питомца перед каждым тестом
//        String petJson = """
//                {
//                    "id": 0,
//                    "category": {
//                        "id": 1,
//                        "name": "dogs"
//                    },
//                    "name": "Buddy",
//                    "photoUrls": ["https://example.com/buddy.jpg"],
//                    "tags": [
//                        {
//                            "id": 1,
//                            "name": "friendly"
//                        }
//                    ],
//                    "status": "available"
//                }
//                """;
//
//        Response response = RestAssured.given()
//                .contentType(ContentType.JSON)
//                .body(petJson)
//                .post(PET_ENDPOINT);
//
//        // Сохраняем ID созданного питомца
//        petId = response.jsonPath().getLong("id");
//        System.out.println("Created pet with ID: " + petId);
//    }

//    @RestApiTest
//    public void testUpdatePet() {
//        // Обновление информации о питомце
//        String updatedPetJson = """
//                {
//                    "id": %d,
//                    "category": {
//                        "id": 1,
//                        "name": "dogs"
//                    },
//                    "name": "Max",
//                    "photoUrls": ["https://example.com/max.jpg"],
//                    "tags": [
//                        {
//                            "id": 1,
//                            "name": "friendly"
//                        }
//                    ],
//                    "status": "sold"
//                }
//                """.formatted(petId);
//
//        Response response = RestAssured.given()
//                .contentType(ContentType.JSON)
//                .body(updatedPetJson)
//                .put(PET_ENDPOINT);
//
//        // Проверки
//        assertEquals(200, response.getStatusCode(), "Failed to update pet");
//        assertEquals("Max", response.jsonPath().getString("name"), "Updated pet name mismatch");
//        assertEquals("sold", response.jsonPath().getString("status"), "Updated pet status mismatch");
//    }
