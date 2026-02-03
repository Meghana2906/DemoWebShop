package com.demowebshop.pages;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import utility.DemoUtil;

@DefaultUrl("http://demowebshop.tricentis.com/login")

public class TestPage extends PageObject {
    // Login elements
   /* @FindBy(id = "Email")
    public WebElement usernameField;

    @FindBy(id = "Password")
    public WebElement passwordField;*/

    @FindBy(xpath = "//input[@value='Log in']")
    public WebElement loginButton;

    // Book item elements
    @FindBy(xpath = "//ul[@class='top-menu']//a[contains(text(),'Books')]")
    public WebElement booksCategory;

    @FindBy(xpath = "(//input[@value='Add to cart'])[1]")
    public WebElement firstBookAddToCartButton;

    // Cart elements
    @FindBy(xpath = "//span[@class='cart-label']")
    public WebElement cartIcon;

    @FindBy(xpath = "//input[@name='discountcouponcode']")
    public WebElement couponCodeField;

    @FindBy(name = "applydiscountcouponcode")
    public WebElement applyCouponButton;

    @FindBy(xpath = "//*[contains(@class,'message') or contains(@class,'coupon-code-error')]")
    public WebElement couponMessage;

    DemoUtil du;

    // Actions
    /*public void enterUsername(String username) {
        du.waitUntilClickable(usernameField);
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        du.waitUntilClickable(passwordField);
        passwordField.clear();
        passwordField.sendKeys(password);
    }*/

    public void clickLogin() {
        du.waitUntilClickable(loginButton);
        loginButton.click();
    }

    public void clickBooksCategory() {
        du.waitUntilClickable(booksCategory);
        booksCategory.click();
    }

    public void addFirstBookToCart() {
        du.waitUntilClickable(firstBookAddToCartButton);
        firstBookAddToCartButton.click();
    }

    public void goToCart() {
        Actions action = new Actions(getDriver());
        action.moveToElement(cartIcon).click().build().perform();
        /*du.waitForNotificationToDisappear();
        du.waitUntilClickable(cartIcon);
        cartIcon.click();*/
    }

    public void enterCouponCode(String code) {
        du.waitUntilClickable(couponCodeField);
        couponCodeField.clear();
        couponCodeField.sendKeys(code);
    }

    public void applyCoupon() {
        du.waitUntilClickable(applyCouponButton);
        applyCouponButton.click();
    }

    public String getCouponMessage() {
        du.waitUntilClickable(couponMessage);
        return couponMessage.getText();
    }
}
