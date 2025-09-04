package api.endpoints;

import api.payload.user;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class userEndPoints {

	
	public static Response createUser(user payload)
	{
	Response response =	given().accept(ContentType.JSON)
		.contentType(ContentType.JSON)
		.body(payload)
		
		.when().post(Routes.post_url);
	
	return response;
	}
	
	public static  Response GetUser(String userName)
	{
	Response response =	given()
		.accept(ContentType.JSON)
		.pathParam("username", userName)  //userName for testing user1
		
		.when().get(Routes.get_url);
		
		return response; 
	}
	
	public static Response UpdateUser(String UpdateUserName, user payload)
	{
		Response response = given().accept(ContentType.JSON)
		        .contentType(ContentType.JSON)
		        .pathParam("username", UpdateUserName)
		        .body(payload)
		        
		        .when().put(Routes.put_url);
		
		          return response; 
		
	}
	
	public static Response DeleteUser(String DeleteUserName)
	{
	Response response =	given().accept(ContentType.JSON)
		    
		       .pathParam("username", DeleteUserName)
		       
		       .when().delete(Routes.delete_url);
	
	
	        return response;
	}
	
	
	 
}
