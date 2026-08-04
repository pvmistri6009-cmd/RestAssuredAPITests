import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class UserApiTests {

    @BeforeClass
    public void setup() {
        // Set the global Base URI for the target API environment
//        RestAssured.baseURI = "https://reqres.in";
        baseURI = "https://petstore.swagger.io";

    }

    @Test(priority = 1)
    public void testGetUsersList()
    {
//        given()
//                .queryParam("page", 2)
//                .when()
//                .get("/api/users")
//                .then()
//                .statusCode(200) // Validates that the request was successful
//                .log().all()     // Logs the complete response data to console
//                .body("page", equalTo(2))
//                .body("data[0].first_name", notNullValue());
    }

    @Test(priority = 2)
    public void testCreateUser() {
        // Construct payload using a simple Key-Value Map representation
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("name", "John Doe");
        requestBody.put("job", "QA Engineer");

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/users")
                .then()
                .statusCode(201) // Validates that a resource was created
                .log().all()
                .body("name", equalTo("John Doe"))
                .body("job", equalTo("QA Engineer"))
                .body("id", notNullValue());
    }
}
