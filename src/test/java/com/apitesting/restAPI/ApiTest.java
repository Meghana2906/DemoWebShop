package com.apitesting.restAPI;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;

public class ApiTest {
    public static void main(String[] args) {
        given()
                .queryParam("CUSTOMER_ID", "68195")
                .queryParam("PASSWORD", "1234!")
                .queryParam("Account_No", "1")
                .when()
                .get("https://demo.guru99.com/V4/sinkministatement.php")
                .then()
                .statusCode(200)
                .body("result.statements.size()", greaterThan(0))
                .log().body();
    }
}
