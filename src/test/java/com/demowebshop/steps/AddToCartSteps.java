package com.demowebshop.steps;

import com.demowebshop.pages.AddToCartPage;
import com.demowebshop.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;
import utility.DemoUtil;

import java.time.Duration;

public class AddToCartSteps {

    LoginPage page = new LoginPage();
    AddToCartPage add = new AddToCartPage();
    DemoUtil du = new DemoUtil();
    WebDriverWait wait;
    SoftAssert softAssert = new SoftAssert();

    @Given("enter username {string} and password {string} and login the page")
    public void enterCredentials(String username, String password) {

        du.navigateToURL("https://demowebshop.tricentis.com/");
        page.doLogin();
        page.enterUsername(username);
        page.enterPassword(password);
        page.clickLoginButton();

    }

    @When("click on Electronics category")
    public void click_on_electronics_category() {
        add.clickElectronics();


    }

    @When("click on cell phones subcategory")
    public void click_on_cell_phones_subcategory() {
        add.clickCellPhones();

    }

    @And("select the desired item")
    public void select_the_desired_item() {

        add.clickSmartPhone();

    }

    @And("I add the item to the cart")
    public void i_add_the_item_to_the_cart() {

        add.clickAddToCartButton();

    }

    @Then("the item should be added to the cart successfully")
    public void the_item_should_be_added_to_the_cart_successfully() {

        du.webDriverWait("//p[@class='content']", Duration.ofSeconds(10));
        String text = add.getDriver().findElement(By.cssSelector(".content")).getText();
        System.out.println("Text is: " + text);

        softAssert.assertTrue(text.contains("The product has been added to your shopping cart"));


    }
}




