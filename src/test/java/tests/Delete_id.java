package tests;

import static io.restassured.RestAssured.*;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;
public class Delete_id {
	
	
	
	@Test
	public void delete_id()
	{
		
		Assert.assertNotNull(Get_Booking_id.b_id , "booking id is null");
		Assert.assertNotNull(Token_generator.Token, "Token is null");	
		
		given()
			.baseUri("https://restful-booker.herokuapp.com")
			.contentType(ContentType.JSON)
			.cookie("token", Token_generator.Token )
			.pathParam("id", Get_Booking_id.b_id)
			//.body("{\\\"username\\\":\\\"admin\\\",\\\"password\\\":\\\"password123\\\"}")
		.when()
			.delete("/booking/{id}")
		.then()
			.statusCode(201)
			.log().all();
		
	}

}
