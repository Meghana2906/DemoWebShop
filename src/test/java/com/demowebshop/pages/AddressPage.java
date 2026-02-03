package com.demowebshop.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import utility.DemoUtil;

public class AddressPage extends PageObject {


    DemoUtil du;

    public void selectBillingAddress() {
        WebElement addressSelect = find(By.xpath("//select[@id='billing-address-select']"));
        Select dropdown = new Select(addressSelect);
        dropdown.selectByValue("4614152");
        du.webDriverWait("//input[@onclick='Billing.save()']", java.time.Duration.ofSeconds(10));
        find(By.xpath("//input[@onclick='Billing.save()']")).click();
    }

    public void selectShippingAddress() {

        Select dropdown = new Select(find(By.xpath("//select[@id='shipping-address-select']")));
        dropdown.selectByValue("4614152");

        du.webDriverWait("//input[@onclick='Shipping.save()']", java.time.Duration.ofSeconds(10));
        find(By.xpath("//input[@onclick='Shipping.save()']")).click();
    }

    public void selectShippingMethod() {
        find(By.xpath("//label[text()='Ground (0.00)']")).click();
        du.webDriverWait("//input[@onclick='ShippingMethod.save()']", java.time.Duration.ofSeconds(10));
        find(By.xpath("//input[@onclick='ShippingMethod.save()']")).click();
    }
}
