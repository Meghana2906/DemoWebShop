package com.demowebshop.steps;

import com.apitesting.payloads.APIController;
import com.apitesting.payloads.PayLoad;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import org.testng.asserts.SoftAssert;

import java.util.HashMap;
import java.util.Map;

public class PlaceAPISteps {

    String BaseURL = "https://rahulshettyacademy.com";
    String PostResource = "/maps/api/place/add/json";
    String GetResource = "/maps/api/place/get/json";
    String updateResource = "/maps/api/place/update/json";
    String DeleteResource = "/maps/api/place/delete/json";
    String placeId;
    SoftAssert softAssert = new SoftAssert();


    @Given("User POST the Location in Maps API and gets 200")
    public void user_post_the_location_in_google_maps_api_and_gets_200() {
        Response response = APIController.performPOST(
                BaseURL, PostResource,
                PayLoad.addPlace(),
                null
        );
        softAssert.assertEquals(response.getStatusCode(), 200, "POST status code");
        JsonPath jsonPath = response.jsonPath();
        placeId = jsonPath.getString("place_id"); // Extract place_id
        softAssert.assertNotNull(placeId, "place_id should not be null");
        softAssert.assertAll();
    }

    @When("User GET the Location from Google Maps API")
    public void user_get_the_location_from_google_maps_api() {

        Map<String, String> queryMap = new HashMap<>();
        queryMap.put("place_id", placeId);
        queryMap.put("key", "qaclick123");

        Response response = APIController.performGET(BaseURL, GetResource, queryMap);

        System.out.println("GET Response: " + response.asString());
        softAssert.assertEquals(response.getStatusCode(), 200, "GET status code");
        softAssert.assertAll();

    }

    @And("User updates Locations Using PUT API")
    public void user_updates_locations_using_put_api() {
        Response response = APIController.performPUT(
                BaseURL, updateResource,
                PayLoad.updatePlace(placeId, "70 Summer walk, USA"),
                null
        );
        softAssert.assertEquals(response.getStatusCode(), 200, "PUT status code");
        // softAssert.assertTrue(response.asString().contains("Address successfully updated"), "Response should contain 'Address successfully updated'");
        softAssert.assertAll();
    }

    @Then("User Deletes Locations using DELETE APIGoogleMaps")
    public void user_deletes_locations_using_delete_apigooglemaps() {
        Response response = APIController.performDELETE(
                BaseURL, DeleteResource,
                PayLoad.deletePlace(placeId),
                null
        );

        softAssert.assertEquals(response.getStatusCode(), 200, "DELETE status code");
        softAssert.assertTrue(response.asString().contains("status\":\"OK"), "Response should contain 'status':'OK'");
        softAssert.assertAll();
    }
}
