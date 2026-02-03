package com.apitesting.restAPI;

import com.apitesting.payloads.PayLoad;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PlaceAPI {

    public static void main(String[] args) {
        RestAssured.baseURI = "https://rahulshettyacademy.com";


        //Post : used to create place
        Response postResponse = given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(PayLoad.addPlace())


                .when()
                .post("/maps/api/place/add/json")

                .then()
                .assertThat().statusCode(200)
                .extract().response();

        //System.out.println("Response: " + response.asString());

        String postResult = postResponse.asString();
        System.out.println("POST Response: " + postResult);

        // Extract place_id from the POST response
        String placeId = postResponse.jsonPath().getString("place_id");
        System.out.println("Added place_id: " + placeId);


        //PUT: Update the address using place_id
        Response putResponse = given()
                .queryParam("key", "qaclick123")
                .header("Content-Type", "application/json")
                .body(PayLoad.updatePlace(placeId, "70 winter walk, USA"))

                .when()
                .put("/maps/api/place/update/json")

                .then()
                .assertThat()
                .statusCode(200)
                .body("msg", equalTo("Address successfully updated"))
                .extract()
                .response();

        String actualAddress = putResponse.jsonPath().getString("address");
        System.out.println(actualAddress);


        // GET: Retrieve place details using place_id
        Response getResponse = given()
                .queryParam("key", "qaclick123")
                .queryParam("place_id", placeId)

                .when()
                .get("/maps/api/place/get/json")

                .then()
                .assertThat().statusCode(200)
                .extract().response();

        String getResult = getResponse.asString();
        System.out.println("GET Response: " + getResult);

    }
}
