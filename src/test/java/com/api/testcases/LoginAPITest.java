package com.api.testcases;

import org.testng.annotations.Test;

import io.restassured.RestAssured;

 import static org.hamcrest.Matchers.*;


public class LoginAPITest {
	
	@Test
	public void LoginTestCasse()
	{
		 RestAssured.baseURI = "https://petstore.swagger.io";

		   // String requestBody = "{ \"username\" : \"admin\", \"password\" : \"password123\" }";

		    RestAssured.given()
		        .header("Content-Type", "application/json")
		        //.body()
		        .when()
		        .post("/booking")
		        .then()
		        .log().all()
		        .statusCode(200);
		       // .body("token", notNullValue());  // verify token is returned
		}
}
