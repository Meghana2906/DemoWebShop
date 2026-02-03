package com.demowebshop.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import utility.DemoUtil;

import java.time.Duration;

public class ShoppingCartPage extends PageObject {


    @FindBy(xpath = "//input[@name='termsofservice']")
    public WebElement termsCheckbox;

    @FindBy(xpath = "//span[text()='Shopping cart']")
    public WebElement cartLink;

    @FindBy(xpath = "//select[@id='CountryId']")
    public WebElement countryDropdown;

    @FindBy(xpath = "//button[@id='checkout']")
    public WebElement checkoutBtn;

    DemoUtil du = new DemoUtil();

    public void clickShoppingCart() {
        Actions action = new Actions(getDriver());
        action.moveToElement(cartLink).click().build().perform();
    }

    public void selectCountry() {
        du.webDriverWait("//select[@id='CountryId']", Duration.ofSeconds(10));
        Select dropdown = new Select(countryDropdown);
        dropdown.selectByVisibleText("India");
    }

    public void termsOfService() {
        du.waitUntilClickable(termsCheckbox);
        if (!termsCheckbox.isSelected()) {
            termsCheckbox.click();
        }
    }

    public void checkoutButton() {
        du.webDriverWait("//button[@id='checkout']", Duration.ofSeconds(10));
        checkoutBtn.click();
    }
}


