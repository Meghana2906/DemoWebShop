package com.demowebshop.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utility.DemoUtil;

import java.time.Duration;

public class AddToCartPage extends PageObject {

    DemoUtil du = new DemoUtil();

    public void clickElectronics() {
        du.webDriverWait("//li[@class='inactive']/a[@href='/electronics']", Duration.ofSeconds(10));
        WebElement electronics = find(By.xpath("//li[@class='inactive']/a[@href='/electronics']"));
        electronics.click();
    }

    public void clickCellPhones() {
        du.webDriverWait("//li[@class='inactive']/a[@href='/cell-phones']", Duration.ofSeconds(10));
        WebElement cellPhones = find(By.xpath("//li[@class='inactive']/a[@href='/cell-phones']"));
        cellPhones.click();
    }

    public void clickSmartPhone() {
        du.webDriverWait("//h2[@class='product-title']/a[text()='Smartphone']", Duration.ofSeconds(10));
        WebElement smartphone = find(By.xpath("//h2[@class='product-title']/a[text()='Smartphone']"));
        smartphone.click();
    }

    public void clickAddToCartButton() {
        WebElement addToCart = find(By.xpath("//input[@class='button-1 add-to-cart-button']"));
        addToCart.click();

    }
}
