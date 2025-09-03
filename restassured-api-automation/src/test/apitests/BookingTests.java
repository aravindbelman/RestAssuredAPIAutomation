package apitests;
import basetest.BaseTest;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class BookingTests extends BaseTest {

    private int bookingId;

    @Test(priority = 1)
    public void createBooking() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("firstname", "Aravind");
        payload.put("lastname", "Belman");
        payload.put("totalprice", 1500);
        payload.put("depositpaid", true);
        payload.put("additionalneeds", "Breakfast");

        Map<String, String> bookingDates = new HashMap<>();
        bookingDates.put("checkin", "2025-09-01");
        bookingDates.put("checkout", "2025-09-10");
        payload.put("bookingdates", bookingDates);

        bookingId = given()
                .spec(reqSpec)
                .body(payload)
                .when()
                .post("/booking")
                .then()
                .statusCode(200)
                .extract()
                .path("bookingid");

        System.out.println("✅ Created booking ID: " + bookingId);
    }

    @Test(priority = 2, dependsOnMethods = "createBooking")
    public void updateBooking() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("firstname", "AravindUpdated");
        payload.put("lastname", "Belman");
        payload.put("totalprice", 2000);
        payload.put("depositpaid", true);
        payload.put("additionalneeds", "Lunch");

        Map<String, String> bookingDates = new HashMap<>();
        bookingDates.put("checkin", "2025-09-05");
        bookingDates.put("checkout", "2025-09-12");
        payload.put("bookingdates", bookingDates);

        given()
                .spec(reqSpec)
                .cookie("token", authToken)
                .body(payload)
                .when()
                .put("/booking/" + bookingId)
                .then()
                .statusCode(200)
                .body("firstname", equalTo("AravindUpdated"));
    }

    @Test(priority = 3, dependsOnMethods = "updateBooking")
    public void deleteBooking() {
        given()
                .spec(reqSpec)
                .cookie("token", authToken)
                .when()
                .delete("/booking/" + bookingId)
                .then()
                .statusCode(201);
    }
}