package tests;

import org.testng.annotations.Test;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
public class Token_generator {
	
	public static String Token;
	
	@Test
	public void Token_Generator()
	{
		
		Token= given()
			.baseUri("https://restful-booker.herokuapp.com")
			.auth().basic("admin", "password123")
			.contentType(ContentType.JSON)
			
			//.body("{\"username\":\"admin\",\"password\":\"password123\"}")
		.when()
			.post("/auth")
		.then()
			.statusCode(anyOf(is(200), is(201)))
			.log().all()
			.extract()
			.path("token");
			
		
		System.out.println("Token value is:" +Token);
	}
		

}
