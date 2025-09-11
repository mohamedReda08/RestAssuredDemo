package day2;

import org.json.JSONObject;
import org.json.JSONTokener;
import org.testng.annotations.Test;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

import static io.restassured.RestAssured.given;

public class PostRequestWithExJsonFile {
    String baseUrl = "https://restful-booker.herokuapp.com/";
    String bookingPath = "booking";

    public PostRequestWithExJsonFile()  {
    }

//    4- Post request body creation using External Json file

    @Test
    public void testWithExJsonFile()throws FileNotFoundException{

        File file = new File("src/body.json");
            FileReader fr = new FileReader(file);
            JSONTokener jsonTokener = new JSONTokener(fr);
            JSONObject requestBody = new JSONObject(jsonTokener);

            given()
                    .contentType("application/json")
                    .body(requestBody.toString()).log().body()
            .when()
                    .post(baseUrl+bookingPath)
            .then()

                    .log().body();
    }
}
