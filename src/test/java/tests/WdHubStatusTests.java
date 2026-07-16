package tests;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.containsString;

public class WdHubStatusTests extends TestBase {

    @Test
    public void statusTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    public void unauthorizedStatusTest() {
        given()
                .log().all()
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));
    }

    @Test
    public void checkingTextSelenoidTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.message", is("Selenoid v2.0.6 built at 2026-06-26_01:25:41AM"));
    }

    @Test
    public void jsonSchemaValidationTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/wdhub_status_response_schema.json"));

    }

    @Test
    public void readyKeyTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .body("value.ready", is(true));
    }

    @Test
    public void unauthorizedDetailedTest() {

        given()
                .log().all()
                .auth().basic("user1", "wrong_password")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));

        given()
                .log().all()
                .when()
                .get("/status") // без авторизации
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));
    }
}