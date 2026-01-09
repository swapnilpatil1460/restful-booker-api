package tests;


import static io.restassured.RestAssured.*;
//import static org.hamcrest.Matchers.*;
import org.testng.annotations.Test;
//import utils.TestData; 
public class Get_Perticular_id {
	
	@Test
	public void get_perticular_id()
	{
			given()
				
				.baseUri("https://restful-booker.herokuapp.com")
				.contentType("application/json")
				 .pathParam("b_id", Get_Booking_id.b_id)
			.when()
				.get("/booking/{b_id}")
				
			.then()
				.statusCode(200)
				.log().all();
				
				
	}
	
}
