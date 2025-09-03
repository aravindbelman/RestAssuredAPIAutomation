package basetest;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

import static io.restassured.RestAssured.given;

import java.util.Map;

public class BaseTest {

    protected RequestSpecification reqSpec;
    protected static String authToken;

    @BeforeClass(alwaysRun = true)
    public void setup() {
        reqSpec = new RequestSpecBuilder()
                .setBaseUri("https://restful-booker.herokuapp.com")
                .setContentType(ContentType.JSON)
                .log(LogDetail.ALL)
                .build();

        // Fetch token for protected APIs
        authToken = given()
                .spec(reqSpec)
                .body(Map.of("username", "admin", "password", "password123"))
                .when()
                .post("/auth")
                .then()
                .statusCode(200)
                .extract()
                .path("token");

        System.out.println("✅ Auth token: " + authToken);
    }
}