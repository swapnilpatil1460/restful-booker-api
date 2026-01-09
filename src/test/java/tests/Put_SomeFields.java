package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class Put_SomeFields {

    @Test
    public void partial_update_booking() {

        // Preconditions
        Assert.assertNotNull(Get_Booking_id.b_id, "Booking ID is null");
        Assert.assertNotNull(Token_generator.Token, "Token is null");

        // PARTIAL payload (only fields you want to change)
        Map<String, Object> partialBooking = new HashMap<>();
        partialBooking.put("firstname", "dinesh_partial");
        partialBooking.put("totalprice", 2500);

        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .cookie("token", Token_generator.Token)
            .pathParam("id", Get_Booking_id.b_id)
            .body(partialBooking)
            .log().uri()
            .log().body()
        .when()
            .patch("/booking/{id}")   // 👈 PATCH
        .then()
            .statusCode(200)
            .body("firstname", equalTo("dinesh_partial"))
            .body("totalprice", equalTo(2500))
            .log().all();
    }
}
