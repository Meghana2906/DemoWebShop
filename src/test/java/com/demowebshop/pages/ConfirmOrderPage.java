package com.demowebshop.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.asserts.SoftAssert;
import utility.DemoUtil;

public class ConfirmOrderPage extends PageObject {

    @FindBy(xpath = "//input[@onclick='ConfirmOrder.save()']")
    public WebElement confirmOrderButton;

    @FindBy(xpath = "//div[@class='title']")
    public WebElement confirmationTitle;

    DemoUtil du;
    SoftAssert softAssert = new SoftAssert();

    public void confirmOrder() {
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
        du.webDriverWait("//input[@onclick='ConfirmOrder.save()']", java.time.Duration.ofSeconds(10));
        confirmOrderButton.click();
    }

    public void confirmationMessage() {
        du.webDriverWait("//div[@class='title']", java.time.Duration.ofSeconds(10));
        String message = confirmationTitle.getText();
        System.out.println(message);
        softAssert.assertEquals(message, "Your order has been successfully processed!", "Order confirmation message does not match.");
        softAssert.assertAll();

    }
}
