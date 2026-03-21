package tests;

import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static org.awaitility.Awaitility.*;
import java.util.concurrent.TimeUnit;

public class Bearer_Token {

	@Test
	public void bearer_token() {
	    String token = "045c15e18d3ad355cdfc7accbda0be86bcca7413b6d1ded2d7f6a5a3f5445a85";

	    await()
	        .atMost(20, TimeUnit.SECONDS)
	        .pollInterval(2, TimeUnit.SECONDS)
	        .ignoreExceptions()
	        .until(() -> {
	            Response response = RestAssured.given()
	                .baseUri("https://gorest.co.in")
	                .header("Authorization", "Bearer " + token)
	            .when()
	                .get("/public/v2/users");
	            
	            return response.getStatusCode() == 200;
	        });
	        
	    System.out.println("API responded with 200 within the time limit!");
	}
}