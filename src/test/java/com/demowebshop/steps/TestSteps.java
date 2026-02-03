package com.demowebshop.steps;

import com.demowebshop.pages.TestPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class TestSteps {
    TestPage testPage;


    @When("I add a book item to the cart")
    public void i_add_a_book_item_to_the_cart() {
        testPage.clickBooksCategory();
        testPage.addFirstBookToCart();
    }

    @And("I go to the cart")
    public void i_go_to_the_cart() {

        testPage.goToCart();
    }

    @And("I apply the coupon code {string}")
    public void i_apply_the_coupon_code(String couponCode) {
        testPage.enterCouponCode(couponCode);
        testPage.applyCoupon();
    }

    @Then("the coupon code should be accepted or rejected accordingly")
    public void the_coupon_code_should_be_accepted_or_rejected_accordingly() {
        String message = testPage.getCouponMessage();
        System.out.println(message);
        Assert.assertTrue("Coupon code message should be displayed", message != null && !message.isEmpty());

    }
}
