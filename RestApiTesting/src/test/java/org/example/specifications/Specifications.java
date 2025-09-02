package org.example.specifications;

public class Specifications {

//    public static RequestSpecification requestSpecification() {
//        return new RequestSpecBuilder()
//                .setBaseUri("https://reqres.in/")
//                .setRelaxedHTTPSValidation()
//                .setContentType(JSON)
//                .setAccept(JSON)
//                .build();
//    }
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
}
