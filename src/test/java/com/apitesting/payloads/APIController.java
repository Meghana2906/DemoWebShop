package com.apitesting.payloads;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class APIController {

    public static Response performPOST(String baseURL, String endpoint, Object obj, String queryParams) {
        RequestSpecification requestSpecification = given().baseUri(baseURL).header("Content-Type", "application/json");
        if (queryParams != null) {
            requestSpecification.queryParam(queryParams);
        }
        return requestSpecification
                .body(obj)
                .log()
                .all()
                .when()
                .post(endpoint)
                .then()
                .log()
                .all()
                .extract().response();
    }

    public static Response performGET(String baseURL, String endpoint, Map<String, String> queryParams) {
        RequestSpecification requestSpecification = given().baseUri(baseURL).header("Content-Type", "application/json");
        if (queryParams != null) {
            requestSpecification.queryParams(queryParams);
        }
        return requestSpecification
                .log()
                .all()
                .when()
                .get(endpoint)
                .then()
                .assertThat()
                .log()
                .all()
                .extract().response();
    }


    public static Response performPUT(String baseURL, String endpoint, Object obj, String queryParams) {
        RequestSpecification requestSpecification = given().baseUri(baseURL).header("Content-Type", "application/json");
        if (queryParams != null) {
            requestSpecification.queryParam(queryParams);
        }
        return requestSpecification
                .body(obj)
                .log()
                .all()
                .when()
                .put(endpoint)
                .then()
                .log()
                .all()
                .extract().response();


    }

    public static Response performDELETE(String baseURL, String endpoint, Object obj, String queryParams) {
        RequestSpecification requestSpecification = given().baseUri(baseURL).header("Content-Type", "application/json");
        if (queryParams != null) {
            requestSpecification.queryParam(queryParams);
        }
        return requestSpecification
                .body(obj)
                .log()
                .all()
                .when()
                .delete(endpoint)
                .then()
                .log()
                .all()
                .extract().response();
    }
}
