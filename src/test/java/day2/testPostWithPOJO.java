package day2;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class testPostWithPOJO {
    String baseurl = "https://simple-books-api.glitch.me";

    @Test
    public void testRegisterRequestWithPojo(){
    POJO_PostRequest data = new POJO_PostRequest();
    data.setFullName("Mohamed Reda");
    data.setEmail("test@mail.com");

    given()
            .contentType("application/json")
            .body(data)
            .log().body()
            .when()
            .post(baseurl+"/api-clients/")
            .then()
            .log().all();

    }
}
