package tests;

import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.lessThan;

public class Basic_auth {
	
	
	@Test
	public void basic_auth()
	{
		given()
			.baseUri("https://httpbin.org")
			.auth().preemptive().basic("user", "passwd")
			
		.when()
			.get("/basic-auth/user/passwd")
		.then()
			.log().all()
			.statusCode(200)
			
			.time(lessThan(2000L));
			
		
		
		
		
	}

}
