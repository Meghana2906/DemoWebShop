package com.demowebshop.steps;

import com.demowebshop.pages.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Step;
import utility.DemoUtil;

public class placeOrderSteps {

    LoginPage page;
    DemoUtil du;
    AddToCartPage add;
    ShoppingCartPage shop;
    AddressPage address;
    PaymentPage payment;
    ConfirmOrderPage confirm;


    @Step
    @Given("enter username {string} and password {string} and login")
    public void enter_username_and_password_and_login(String username, String password) {

        du.navigateToURL("https://demowebshop.tricentis.com/");
        page.doLogin();
        page.enterUsername(username);
        page.enterPassword(password);
        page.clickLoginButton();


    }

    @When("click on electronics and select cell phones subcategory")
    public void click_on_electronics_and_select_cell_phones_subcategory() {

        du.webDriverWait("//li[@class='inactive']/a[@href='/electronics']", java.time.Duration.ofSeconds(10));
        add.clickElectronics();
        add.clickCellPhones();
        add.clickSmartPhone();


    }

    @And("select the desired item and add to cart")
    public void select_the_desired_item_and_add_to_cart() {

        add.clickAddToCartButton();

    }

    @And("click on cart icon and proceed to checkout")
    public void click_on_cart_icon_and_proceed_to_checkout() {
        shop.clickShoppingCart();
        // shop.selectCountry();
        shop.termsOfService();
        shop.checkoutButton();


    }

    @And("enter shipping details and select shipping method")
    public void enter_shipping_details_and_select_shipping_method() {

        address.selectBillingAddress();
        address.selectShippingAddress();
        address.selectShippingMethod();


    }

    @And("enter payment information and review the order")
    public void enter_payment_information_and_review_the_order() {

        payment.selectPaymentMethod();
        payment.paymentInfo();

    }

    @Then("click on Place Order and the order should be placed successfully")
    public void click_on_place_order_and_the_order_should_be_placed_successfully() {

        confirm.confirmOrder();
        confirm.confirmationMessage();

    }
}


