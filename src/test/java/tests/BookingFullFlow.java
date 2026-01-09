package tests;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import io.restassured.http.ContentType;

public class BookingFullFlow {

    // shared for this test class only
    private static Integer bookingId;
    private static String token;

    @BeforeClass
    public void createBookingAndToken() {
        // -------- 1) Create a new booking (so test is isolated) ----------
        Map<String, Object> booking = new HashMap<>();
        booking.put("firstname", "initial");
        booking.put("lastname", "user");
        booking.put("totalprice", 100);
        booking.put("depositpaid", true);
        booking.put("additionalneeds", "none");

        Map<String, String> dates = new HashMap<>();
        dates.put("checkin", "2018-01-01");
        dates.put("checkout", "2019-01-01");
        booking.put("bookingdates", dates);

        bookingId =
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .body(booking)
            .log().uri()
            .log().body()
        .when()
            .post("/booking")
        .then()
            .statusCode(anyOf(is(200), is(201)))
            .body("bookingid", notNullValue())
            .extract()
            .path("bookingid");

        System.out.println("Created bookingId = " + bookingId);
        Assert.assertNotNull(bookingId, "bookingId should not be null after create");

        // -------- 2) Generate auth token ----------
        token =
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .body("{\"username\":\"admin\",\"password\":\"password123\"}")
            .log().uri()
            .log().body()
        .when()
            .post("/auth")
        .then()
            .statusCode(anyOf(is(200), is(201)))
            .body("token", notNullValue())
            .extract()
            .path("token");

        System.out.println("Generated token = " + token);
        Assert.assertNotNull(token, "token should not be null after auth");
    }

    @Test
    public void updateBookingToDinesh() {
        // Prepare the full updated payload you want stored
        Map<String, Object> updatedBooking = new HashMap<>();
        updatedBooking.put("firstname", "dinesh");         // desired change
        updatedBooking.put("lastname", "patil");
        updatedBooking.put("totalprice", 1600);
        updatedBooking.put("depositpaid", true);
        updatedBooking.put("additionalneeds", "dinner");

        Map<String, String> dates = new HashMap<>();
        dates.put("checkin", "2018-01-01");
        dates.put("checkout", "2019-01-01");
        updatedBooking.put("bookingdates", dates);

        // PUT /booking/{id} with cookie token
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .contentType(ContentType.JSON)
            .cookie("token", token)
            .pathParam("id", bookingId)
            .body(updatedBooking)
            .log().uri()
            .log().body()
        .when()
            .put("/booking/{id}")
        .then()
            .statusCode(200)
            .body("firstname", equalTo("dinesh"))
            .body("lastname", equalTo("patil"))
            .body("totalprice", equalTo(1600))
            .body("bookingdates.checkin", equalTo("2018-01-01"))
            .body("bookingdates.checkout", equalTo("2019-01-01"))
            .body("additionalneeds", equalTo("dinner"))
            .log().all();
    }

    @Test(dependsOnMethods = "updateBookingToDinesh")
    public void verifyBookingIsUpdated() {
        // GET and assert the stored values to double-check server
        given()
            .baseUri("https://restful-booker.herokuapp.com")
            .pathParam("id", bookingId)
            .log().uri()
        .when()
            .get("/booking/{id}")
        .then()
            .statusCode(200)
            .body("firstname", equalTo("dinesh"))
            .body("lastname", equalTo("patil"))
            .body("totalprice", equalTo(1600))
            .body("bookingdates.checkin", equalTo("2018-01-01"))
            .body("additionalneeds", equalTo("dinner"))
            .log().all();
    }

    @AfterClass
    public void cleanup() {
        // Delete the booking (cleanup). If delete fails, just print response (do not block)
        if (bookingId != null && token != null) {
            try {
                given()
                    .baseUri("https://restful-booker.herokuapp.com")
                    .cookie("token", token)
                    .pathParam("id", bookingId)
                    .log().uri()
                .when()
                    .delete("/booking/{id}")
                .then()
                    .statusCode(anyOf(is(201), is(200))); // API may return 201 on delete
                System.out.println("Deleted bookingId = " + bookingId);
            } catch (AssertionError ae) {
                System.out.println("Cleanup delete failed for bookingId=" + bookingId + " : " + ae.getMessage());
            } catch (Exception e) {
                System.out.println("Cleanup exception: " + e.getMessage());
            }
        }
    }
}
