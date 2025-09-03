package org.example.specifications;

import io.restassured.http.ContentType;
import io.restassured.response.ValidatableResponse;
import org.apache.http.HttpStatus;
import org.example.objects.Endpoints;

import static io.restassured.RestAssured.given;

public class Specifications {

    public static ValidatableResponse requestSpecificationGet(String endpoint, int statusCode, ContentType contentType) {
        return
                given()
                        .when()
                        .get(endpoint)
                        .then()
                        .statusCode(statusCode)
                        .contentType(contentType);
    }

    public static ValidatableResponse requestSpecificationPost(String endpoint, int statusCode, ContentType contentType, String requestBody) {
        return given()
                .contentType(contentType)
                .body(requestBody)
                .when()
                .post(endpoint)
                .then()
                .statusCode(statusCode);
    }


}


//
//    public static ResponseSpecification responseSpecificationScOk() {
//        return new ResponseSpecBuilder()
//                .log(LogDetail.STATUS)
//                .expectContentType(JSON)
//                .expectStatusCode(HttpStatus.SC_OK)
//                .expectResponseTime(lessThanOrEqualTo(3L), SECONDS)
//                .build();
//    }
    /*
     @Test
    @DisplayName("Тестирование тестового запроса Post с проверкой status code = 201")
    public void postRequestCheckStatusCode() {
        RestAssured.given()
                   .spec(requestSpecification())//---> Указание RequestSpecification для формирования request
                   .body(new UserDTO("morpheus", "leader"))//---> body для запроса с методом POST
                   .post("/api/users")//---> Endpoint для выполнения запроса GET
                   .then()
                   .statusCode(HttpStatus.SC_CREATED);//---> Проверка статус код
    }

    @Test
    @DisplayName("Тестирование тестового запроса Post c проверкой key/value по полям name, job")
    public void postRequestCheckResponseJsonBody() {
        RestAssured.given()
                   .spec(requestSpecification())//---> Указание RequestSpecification для формирования request
                   .body(new UserDTO("morpheus", "leader"))//---> body для запроса с методом POST
                   .post("/api/users")//---> Endpoint для выполнения запроса GET
                   .then()
                   .statusCode(HttpStatus.SC_CREATED)//---> Проверка статус код
                   .assertThat()
                   .body("name", Matchers.is("morpheus"))//---> Проверка Body по key и value в json
                   .body("job", Matchers.is("leader"));//---> Проверка Body по key и value в json
    }
     */