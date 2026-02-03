package com.demowebshop.pages;

import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;
import utility.DemoUtil;

public class PaymentPage extends PageObject {

    DemoUtil du;

    public void selectPaymentMethod() {

        find(By.xpath("//label[text()='Cash On Delivery (COD) (7.00)']")).click();
        du.webDriverWait("//input[@onclick='PaymentMethod.save()']", java.time.Duration.ofSeconds(10));
        find(By.xpath("//input[@onclick='PaymentMethod.save()']")).click();

    }

    public void paymentInfo() {
        du.webDriverWait("//input[@onclick='PaymentInfo.save()']", java.time.Duration.ofSeconds(10));
        find(By.xpath("//input[@onclick='PaymentInfo.save()']")).click();
    }

}
