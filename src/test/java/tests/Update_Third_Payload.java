package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Update_Third_Payload {

    @Test
    public void update_perticular_id() {

        // Safety checks
        Assert.assertNotNull(Get_Booking_id.b_id, "Booking ID is null. Ensure Get_Booking_id ran first.");
        Assert.assertNotNull(Token_generator.Token, "Token is null. Ensure Token_generator ran first.");

        Map<String, Object> booking = new HashMap<>();
        booking.put("firstname", "dinesh");
        booking.put("lastname", "patil");
        booking.put("totalprice", 1600);
        booking.put("depositpaid", true);
        booking.put("additionalneeds", "dinner");

        Map<String, String> dates = new HashMap<>();
        dates.put("checkin", "2018-01-01");
        dates.put("checkout", "2019-01-01");
        booking.put("bookingdates", dates); // important!

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .cookie("token", Token_generator.Token) // auth as cookie
            .pathParam("id", Get_Booking_id.b_id)
            .body(booking)
            .log().uri()
            .log().body()
        .when()
            .put("/booking/{id}")
        .then()
            .statusCode(200)
            .body("firstname", equalTo("dinesh"))
            .body("lastname", equalTo("patil"))
            .body("totalprice", equalTo(1600))
            .log().all();
    }
}
