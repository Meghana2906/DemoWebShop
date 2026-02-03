package com.demowebshop.steps;

import com.apitesting.payloads.APIController;
import com.apitesting.requestPreperation.RequestPOSTAPI;
import io.cucumber.java.en.Given;
import io.restassured.response.Response;
import org.testng.Assert;


public class GoogleMapsSteps {

    String baseURI = "https://api.restful-api.dev";
    RequestPOSTAPI requestBody = new RequestPOSTAPI();

    @Given("User POST the Location in Google Maps API and gets {int}")
    public void userPerformsPOST(int code) {
        Response response = APIController.performPOST(
                baseURI, "/objects",
                requestBody.prepareTheRequestBodyUsingPOJO(),
                null
        );
        Assert.assertEquals(code, response.statusCode());


    }
}
