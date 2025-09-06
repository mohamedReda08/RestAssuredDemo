package tests;

import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static io.restassured.config.EncoderConfig.encoderConfig;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.equalTo;

/*
* given()
*   for prerequisites like content type, set cookies, add auth, add params, set headers info, etc...
* when()
*   for requests itself like: get, post, put, update and delete
* then()
*   for actions like: validate response status code, extract response, extract headers cookies & responce body */

/*{
    "data": {
        "id": 2,
        "email": "janet.weaver@reqres.in",
        "first_name": "Janet",
        "last_name": "Weaver",
        "avatar": "https://reqres.in/img/faces/2-image.jpg"
    },
    "support": {
        "url": "https://contentcaddy.io?utm_source=reqres&utm_medium=json&utm_campaign=referral",
        "text": "Tired of writing endless social media content? Let Content Caddy generate it for you."
    }
}*/
public class HttpRequests {

    private static final Logger log = LoggerFactory.getLogger(HttpRequests.class);
    String baseUrl = "https://reqres.in/";
    int userId;
    @Test
    public void getUser(){
        given()
        .when()
                .get(baseUrl+"api/users/2")
                .then()
                .statusCode(200)
                .log().body();
    }

    @Test
    public void getUsersList(){
        when()
                .get(baseUrl+"api/users?page=2")
                .then()
                .statusCode(200)
                .body("page",equalTo(2))
                .log().all();
    }

    @Test

    public void createUser(){
        HashMap data = new HashMap<>();
        data.put("name", "morpheus");
        data.put("job", "leader");


        userId = given()
                .headers("x-api-key", "reqres-free-v1")
                .contentType("application/json")
                .body(data)
        .when()
        .post(baseUrl+"api/users")
                .jsonPath().getInt("id");
        System.out.println("User ID is "+userId);
    }

    @Test(dependsOnMethods ="createUser")
    public void updateUser(){
        HashMap data = new HashMap<>();
        data.put("name", "updatedName");
        data.put("job", "leader");

        given()
                .headers("x-api-key", "reqres-free-v1")
                .contentType("application/json")
                .body(data)
                .when()
                .put(baseUrl+"api/users/"+userId)
                .then().statusCode(200)
                .log().all();
    }

    @Test(dependsOnMethods = "createUser")
    public void deleteUser(){
        given()
                .headers("x-api-key", "reqres-free-v1")
                .contentType("application/json")
                .when()
                .delete(baseUrl+"api/users/"+userId)
                .then()
                .statusCode(204)
                .log().body();
    }
}
