package com.ejada.api;

import com.ejada.config.ConfigManager;
import io.qameta.allure.Description;
import io.qameta.allure.Feature;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.*;

/**
 * REST Assured tests against the Simple Books API.
 * Note: API has evolved since the original docs; current base URL is https://simple-books-api.click
 * This test performs a full workflow: health check, book operations, client registration, order management.
 */
@Feature("Simple Books API")
public class SimpleBooksApiTest {

    private String authToken;
    private String orderId;
    private final String CLIENT_EMAIL = "testuser_" + System.currentTimeMillis() + "@ejada.com";
    private final String CLIENT_NAME  = "Ejada Tester";
    private static final int TEST_BOOK_ID = 1;

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = ConfigManager.getInstance().getApiBaseUrl();
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
    }

    // ── 1. Health check ──────────────────────────────────────────────────────
    @Test(priority = 1)
    @Description("Verify the API status endpoint returns 200 OK")
    public void testApiStatus() {
        given()
            .when()
                .get("/status")
            .then()
                .statusCode(200)
                .body("status", equalTo("OK"));
    }

    // ── 2. List all books ─────────────────────────────────────────────────────
    @Test(priority = 2)
    @Description("GET /books — verify list is non-empty and each book has an id and name")
    public void testGetAllBooks() {
        given()
            .when()
                .get("/books")
            .then()
                .statusCode(200)
                .body("$", not(empty()))
                .body("[0].id",   notNullValue())
                .body("[0].name", notNullValue());
    }

    // ── 3. List only fiction books ────────────────────────────────────────────
    @Test(priority = 3)
    @Description("GET /books?type=fiction — all returned books must be fiction")
    public void testGetFictionBooks() {
        given()
            .queryParam("type", "fiction")
            .when()
                .get("/books")
            .then()
                .statusCode(200)
                .body("type", everyItem(equalTo("fiction")));
    }

    // ── 4. Get single book ────────────────────────────────────────────────────
    @Test(priority = 4)
    @Description("GET /books/1 — verify book details")
    public void testGetSingleBook() {
        given()
            .pathParam("bookId", TEST_BOOK_ID)
            .when()
                .get("/books/{bookId}")
            .then()
                .statusCode(200)
                .body("id",   equalTo(TEST_BOOK_ID))
                .body("name", notNullValue());
    }

    // ── 5-10. Full order workflow ──────────────────────────────────────────────
    @Test
    @Description("Full order workflow: register client, submit order, get orders, update order, delete order")
    public void testFullOrderWorkflow() {
        // Register API client
        String registerBody = String.format("{\"clientName\": \"%s\", \"clientEmail\": \"%s\"}", CLIENT_NAME, CLIENT_EMAIL);
        Response registerResponse = given()
            .contentType(ContentType.JSON)
            .body(registerBody)
            .when()
                .post("/api-clients")
            .then()
                .statusCode(201)
                .body("accessToken", notNullValue())
                .extract().response();
        authToken = registerResponse.jsonPath().getString("accessToken");
        assertThat(authToken).as("Auth token should not be blank").isNotBlank();

        // Submit an order
        String orderBody = "{\"bookId\": " + TEST_BOOK_ID + ", \"customerName\": \"" + CLIENT_NAME + "\"}";
        Response orderResponse = given()
            .contentType(ContentType.JSON)
            .header("Authorization", "Bearer " + authToken)
            .body(orderBody)
            .when()
                .post("/orders")
            .then()
                .statusCode(201)
                .body("created", equalTo(true))
                .body("orderId", notNullValue())
                .extract().response();
        orderId = orderResponse.jsonPath().getString("orderId");
        assertThat(orderId).as("Order ID should not be blank").isNotBlank();

        // Get all orders
        given()
            .header("Authorization", "Bearer " + authToken)
            .when()
                .get("/orders")
            .then()
                .statusCode(200)
                .body("$", not(empty()));

        // Get single order
        given()
            .header("Authorization", "Bearer " + authToken)
            .pathParam("orderId", orderId)
            .when()
                .get("/orders/{orderId}")
            .then()
                .statusCode(200)
                .body("id",           notNullValue())
                .body("bookId",       equalTo(TEST_BOOK_ID))
                .body("customerName", equalTo(CLIENT_NAME));

        // Update order
        String updatedName = "Updated Ejada Tester";
        String updateBody = "{\"customerName\": \"" + updatedName + "\"}";
        given()
            .contentType(ContentType.JSON)
            .header("Authorization", "Bearer " + authToken)
            .pathParam("orderId", orderId)
            .body(updateBody)
            .when()
                .patch("/orders/{orderId}")
            .then()
                .statusCode(204);
        // Verify update
        given()
            .header("Authorization", "Bearer " + authToken)
            .pathParam("orderId", orderId)
            .when()
                .get("/orders/{orderId}")
            .then()
                .statusCode(200)
                .body("customerName", equalTo(updatedName));

        // Delete order
        given()
            .header("Authorization", "Bearer " + authToken)
            .pathParam("orderId", orderId)
            .when()
                .delete("/orders/{orderId}")
            .then()
                .statusCode(204);
        // Confirm deletion
        given()
            .header("Authorization", "Bearer " + authToken)
            .pathParam("orderId", orderId)
            .when()
                .get("/orders/{orderId}")
            .then()
                .statusCode(404);
    }

    // ── 11. Negative: order without auth ──────────────────────────────────────
    @Test
    @Description("POST /orders without Authorization header should return 401")
    public void testOrderWithoutAuth() {
        given()
            .contentType(ContentType.JSON)
            .body("{\"bookId\": " + TEST_BOOK_ID + ", \"customerName\": \"No Auth\"}")
            .when()
                .post("/orders")
            .then()
                .statusCode(401);
    }

    // ── 12. Negative: get non-existent book ───────────────────────────────────
    @Test(priority = 12)
    @Description("GET /books/9999 — should return 404 for non-existent book")
    public void testGetNonExistentBook() {
        given()
            .pathParam("bookId", 9999)
            .when()
                .get("/books/{bookId}")
            .then()
                .statusCode(404);
    }
}
