package tests;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.restassured.RestAssured;
import model.User;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import utils.APIUtils;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;
import utils.ReportManager;

import java.util.*;

public class PetStoreAPITests {

    ExtentReports extent;
    ExtentTest test;
    User newUser, newUser2, updatedUser;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://petstore.swagger.io";
        extent = ReportManager.getInstance();
    }

    @Test(priority = 1)
    public void create_user_with_list() {
        test = extent.createTest("Create user with list");


        newUser = new User();
        newUser.setId(6);
        newUser.setUsername("test989");
        newUser.setFirstName("test9384");
        newUser.setLastName("test0239");
        newUser.setEmail("test232@sample.com");
        newUser.setPassword("test989");
        newUser.setPhone("9876453423");
        newUser.setUserStatus(1);

        newUser2 = new User();
        newUser2.setId(7);
        newUser2.setUsername("test989_2");
        newUser2.setFirstName("test9384_2");
        newUser2.setLastName("test0239_2");
        newUser2.setEmail("test232_2@sample.com");
        newUser2.setPassword("test989_2");
        newUser2.setPhone("9876453498");
        newUser2.setUserStatus(1);


        List<User> users = new ArrayList<>();
        users.add(newUser);
        users.add(newUser2);
        Response response = APIUtils.postRequest(test,
                "/v2/user/createWithList",
                users
        );

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "ok");
    }

    @Test(priority = 1)
    public void create_single_user() {

        test = extent.createTest("Create single user");
        newUser = new User();
        newUser.setId(6);
        newUser.setUsername("test989_3");
        newUser.setFirstName("test9384_3");
        newUser.setLastName("test0239_3");
        newUser.setEmail("test232_3@sample.com");
        newUser.setPassword("test989_3");
        newUser.setPhone("9876453423_3");
        newUser.setUserStatus(1);

        Response response = APIUtils.postRequest(test,
                "/v2/user",
                newUser
        );
        Assert.assertEquals(response.getStatusCode(), 200);
    }

    @Test(priority = 2)
    public void get_user() {
        test = extent.createTest("Get user");
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", newUser.getUsername());

        Response response = APIUtils.getRequest(test, "/v2/user/{username}", pathParams, true);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getInt("id"), newUser.getId());
        Assert.assertEquals(response.jsonPath().getString("username"), newUser.getUsername());
        Assert.assertEquals(response.jsonPath().getString("firstName"), newUser.getFirstName());
        Assert.assertEquals(response.jsonPath().getString("lastName"), newUser.getLastName());
        Assert.assertEquals(response.jsonPath().getString("email"), newUser.getEmail());
        Assert.assertEquals(response.jsonPath().getString("password"), newUser.getPassword());
    }

    @Test(priority = 3)
    public void login_user() {
        test = extent.createTest("Login user");
        Map<String, String> queryParams = new HashMap<>();
        queryParams.put("username", newUser.getUsername());
        queryParams.put("password", newUser.getPassword());
        Response response = APIUtils.getRequest(test, "/v2/user/login", queryParams);
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertTrue(response.jsonPath().getString("message").contains("logged in user session"));
    }

    @Test(priority = 4)
    public void update_user() {
        test = extent.createTest("Update user");
        updatedUser = new User();
        updatedUser.setId(newUser.getId());
        updatedUser.setUsername("updated_user");
        updatedUser.setFirstName(newUser.getFirstName());
        updatedUser.setLastName(newUser.getLastName());
        updatedUser.setEmail(newUser.getEmail());
        updatedUser.setPassword(newUser.getPassword());
        updatedUser.setUserStatus(newUser.getUserStatus());

        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", newUser.getUsername());

        Response response = APIUtils.putRequest(test,
                "/v2/user/{username}", pathParams,
                updatedUser
        );

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), String.valueOf(updatedUser.getId()));
    }

    @Test(priority = 5)
    public void logout_user() {
        test = extent.createTest("Logout user");
        Response response = APIUtils.getRequest(test, "/v2/user/logout");

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), "ok");
    }

    @Test(priority = 6)
    public void delete_user() {
        test = extent.createTest("Delete user");
        Map<String, String> pathParams = new HashMap<>();
        pathParams.put("username", updatedUser.getUsername());

        Response response = APIUtils.deleteRequest(test, "/v2/user/{username}", pathParams);

        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertEquals(response.jsonPath().getString("message"), updatedUser.getUsername());
    }

    @AfterClass
    public void tearDown() {
        extent.flush(); // generates the report
    }

}