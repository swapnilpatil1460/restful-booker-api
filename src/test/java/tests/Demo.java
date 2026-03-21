package tests;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
public class Demo {
	
	
	@Test
	public void demo1()
	{
		
		given()
			.baseUri("https://restful-booker.herokuapp.com")
			.contentType(ContentType.JSON)
			
		.when()
			.get("/booking")
		.then()
			.statusCode(200)
			.log().all();
			
		
	}

}
