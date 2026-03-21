package tests;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.annotations.Test;

public class Get_Booking_id {
    
	public static Integer b_id;
    @Test
    public void TestGetUsers() {
        
    		b_id=  given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType("application/json")  // ✅ Fixed!
        .when()
            .get("/booking")
        .then()	
        	.contentType("application/json")
        	.body("bookingid", notNullValue())
            .statusCode(200)
            .time(lessThan(2000L))
            .log().all()
            .extract()
        	.path("bookingid[0]");
    		
    	
    	 if(b_id !=null) {
    		    System.out.println("Booking id:"+b_id);
    		    }
    }
   
}