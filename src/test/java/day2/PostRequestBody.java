package day2;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import org.testng.annotations.Test;

import java.util.HashMap;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;


/*
 * Different ways to create request body
 * 1- Post request body creation Using Hashmap
 * 2- Post request body creation using Org.json library
 * 3- Post request body creation using POJO class "Plain Old Java Object"
 * 4- Post request body creation using External Json file
 * */

/**
 *
 */
public class PostRequestBody {

    // 1- Post request body creation Using Hashmap
   @Test
    public void testPostUsingHashmap(){
       HashMap data = new HashMap<>();
       data.put("name", "Scott");
       data.put("location", "France");
       data.put("Phone", "123456");
       String[] courseArr ={"C", "C++"};
       data.put("Courses", courseArr);

       given()
               .contentType("application/json")
                    .body(data)
               .when()
                    .post()
               .then()
                    .statusCode(201)
                    .body("name", equalTo("Scott"))
               .body("Courses[0]", equalTo("C"))
               .header("Content-type", equalTo("application/json"))
               .log().all();
   }

//   2- Post request body creation using Org.json library
    @Test
    public void testPostUsingJsonLib(){
        JsonObject data = new JsonObject();
        data.addProperty("name", "Scott");
        data.addProperty("location", "France");
        data.addProperty("Phone", "123456");
        String[] courseArr ={"C", "C++"
        };
        JsonArray courses = new JsonArray();
        for (String course : courseArr) {
            courses.add(course);
        }
        data.add("Courses", courses);


        System.out.println(data.toString());
        given()

                .contentType("application/json")
                .body(data)
                .when()
                .post()
                .then()
                .statusCode(201)
                .body("name", equalTo("Scott"))
                .body("Courses[0]", equalTo("C"))
                .header("Content-type", equalTo("application/json"))
                .log().all();
    }

//    3- Post request body creation using POJO class "Plain Old Java Object"
    @Test
    public void testPostUsingPOJO(){
        POJO_Demo pojoPostRequest = new POJO_Demo();
        pojoPostRequest.setName("Scott");
        pojoPostRequest.setLocation("London");
        pojoPostRequest.setPhone("123456");
        pojoPostRequest.setCoursesArr(new String[]{"C++", "C"});

        System.out.println(pojoPostRequest.toString());

        given()
                .contentType("application/json")
              .body(pojoPostRequest)
        .when()
                .post()
                .then()
                .log().all();
    }
}
