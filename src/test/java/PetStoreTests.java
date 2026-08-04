import io.restassured.RestAssured;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetStoreTests {

    @BeforeClass
    public void setup(){
        RestAssured.baseURI="https://petstore.swagger.io";
    }

    @Test
    public void test_createWithList(){
        given()
                .contentType(ContentType.JSON)
                .body("[\n" +
                "  {\n" +
                "    \"id\": 5,\n" +
                "    \"username\": \"pvmistri\",\n" +
                "    \"firstName\": \"pooja\",\n" +
                "    \"lastName\": \"mistri\",\n" +
                "    \"email\": \"pvmistri24@gmail.com\",\n" +
                "    \"password\": \"pvmistri304\",\n" +
                "    \"phone\": \"9876453423\",\n" +
                "    \"userStatus\": 1\n" +
                "  }\n" +
                "]")
                .when()
                .post("/v2/user/createWithList")
                .then()
                .statusCode(200);

    }
}
