package com.demowebshop.steps;

import com.demowebshop.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.asserts.SoftAssert;
import utility.DemoUtil;


public class LoginSteps {

    LoginPage page;
    DemoUtil du;
    SoftAssert softAssert = new SoftAssert();


    @Given("click on the login")
    public void navigateToLoginPage() {

        //    du.navigateToURL("https://demowebshop.tricentis.com/");
        page.doLogin();

    }

    @When("enter username {string} and password {string}")
    public void enterCredentials(String username, String password) {
        page.enterUsername(username);
        page.enterPassword(password);

    }

    @And("click login button to enter")
    public void clickLoginButton() {
        page.clickLoginButton();
    }

    @Then("validate the login")
    public void validateLogin() {

        softAssert.assertEquals(page.getDriver().getTitle(), "Demo Web Shop");
        softAssert.assertAll();

    }


}
