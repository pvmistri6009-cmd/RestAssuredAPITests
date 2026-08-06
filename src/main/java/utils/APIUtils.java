package utils;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class APIUtils {

    /**
     * Returns common request specification
     */
    public static RequestSpecification getRequestSpec() {
        return RestAssured.given()
                .contentType(ContentType.JSON);
    }


    /**
     * Generic POST method
     */
    public static Response postRequest(ExtentTest test, String endpoint, Object body) {
        Response resp = getRequestSpec()
                .body(body)
                .when()
                .post(endpoint);
        System.out.println("*** POST REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, "*** POST REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }

    /**
     * Generic GET method with query params
     */
    public static Response getRequest(ExtentTest test, String endpoint, Map<String, String> queryParams) {

        Response resp = getRequestSpec()
                .given().queryParams(queryParams)
                .when()
                .get(endpoint);
        System.out.println("*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO,"*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO,resp.asPrettyString());
        return resp;
    }

    /**
     * Generic GET method with path params
     */
    public static Response getRequest(ExtentTest test, String endpoint, Map<String, String> pathParams, boolean hasPathParams) {
        Response resp = getRequestSpec()
                .given().pathParams(pathParams)
                .when()
                .get(endpoint);
        System.out.println("*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, "*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }

    /**
     * Generic GET method with query params and path params
     */
    public static Response getRequest(ExtentTest test, String endpoint, Map<String, String> queryParams, Map<String, String> pathParams) {
        Response resp = getRequestSpec()
                .given().queryParams(queryParams)
                .pathParams(pathParams)
                .when()
                .get(endpoint);
        System.out.println("*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, "*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }


    /**
     * Generic GET method
     */
    public static Response getRequest(ExtentTest test, String endpoint) {
        Response resp = getRequestSpec()
                .when()
                .get(endpoint);
        System.out.println("*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, "*** GET REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }

    /**
     * Generic PUT method
     */
    public static Response putRequest(ExtentTest test, String endpoint, Object body) {
        Response resp = getRequestSpec()
                .body(body)
                .when()
                .put(endpoint);
        System.out.println("*** PUT REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, "*** PUT REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }

    /**
     * Generic PUT method with path params
     */
    public static Response putRequest(ExtentTest test, String endpoint, Map<String, String> pathParams, Object body) {
        Response resp = getRequestSpec()
                .body(body)
                .given().pathParams(pathParams)
                .when()
                .put(endpoint);
        System.out.println("*** PUT REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, "*** PUT REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }

    /**
     * Generic DELETE method
     */
    public static Response deleteRequest(ExtentTest test, String endpoint, Map<String, String> pathParams) {
        Response resp = getRequestSpec()
                .given()
                .pathParams(pathParams)
                .when()
                .delete(endpoint);
        System.out.println("*** DELETE REQUEST for url -> " + RestAssured.baseURI + endpoint);
        System.out.println(resp.asPrettyString());
        test.log(Status.INFO, "*** DELETE REQUEST for url -> " + RestAssured.baseURI + endpoint);
        test.log(Status.INFO, resp.asPrettyString());
        return resp;
    }

}