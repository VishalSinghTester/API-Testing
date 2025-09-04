package api.testcases;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.userEndPoints;
import api.payload.user;
import io.restassured.response.Response;


public class UesrTest {
	
	Faker faker; 
	user userPayload;
	@BeforeClass
	public void genrateTestData()
	{
		
		faker = new Faker();
		userPayload = new user();
		
		userPayload.setId(faker.idNumber().hashCode());
	//	userPayload.setUsername(faker.name().username());
		userPayload.setUsername("testuser" + faker.number().digits(4));
		userPayload.setFirstName(faker.name().firstName());
		userPayload.setLastName(faker.name().lastName());
		userPayload.setEmail(faker.internet().safeEmailAddress());
		userPayload.setPassword(faker.internet().password());
		userPayload.setPhone(faker.phoneNumber().cellPhone());
		userPayload.setUserStatus(1); 
		
		System.out.println("Created username: " + this.userPayload.getUsername());
	}
	
	@Test(priority=1)
	public void testCreateUser()
	{
	Response response =	userEndPoints.createUser(userPayload);
	response.then().log().all();
	
	//validation
	Assert.assertEquals(response.getStatusCode(), 200);
	
	}
	
	@Test(priority=2)
	public void testGetUser()
	{
	Response response =	userEndPoints.GetUser(this.userPayload.getUsername());
	response.then().log().all();
	
	Assert.assertEquals(response.getStatusCode(), 200);
		
   String Email = response.jsonPath().getString("email");
   System.out.println("Your email is : " + Email);
		
	}
	
	@Test(priority=3)
	public void testUpdateUser()
	{
		userPayload.setFirstName(faker.name().firstName());
		System.out.println("Newly Created first name is -------->: " + this.userPayload.getFirstName());
		
		
		Response response = userEndPoints.UpdateUser(this.userPayload.getUsername(), userPayload);
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
		
		Response response1 =	userEndPoints.GetUser(this.userPayload.getUsername());
		response1.then().log().all();
	}
	
	@Test(priority=4)
	public void TestDeleteUser()
	{
		Response response = userEndPoints.DeleteUser(userPayload.getUsername());
		response.then().log().all();
		
		Assert.assertEquals(response.getStatusCode(), 200);
	}
	
}
