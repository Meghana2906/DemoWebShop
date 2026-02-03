package com.demowebshop.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginPage extends PageObject {


    public void doLogin() {
        find(By.linkText("Log in")).click();

    }

    public void enterUsername(String username) {
        WebElement usernameField = getDriver().findElement(By.id("Email"));
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        WebElement passwordField = getDriver().findElement(By.id("Password"));
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        WebElement loginButton = getDriver().findElement(By.cssSelector("input.button-1.login-button"));
        loginButton.click();
    }


}
