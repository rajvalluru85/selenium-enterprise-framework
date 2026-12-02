package com.rajvalluru.selenium.pages;

import com.rajvalluru.selenium.data.CustomerInfo;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME = testId("firstName");
    private static final By LAST_NAME = testId("lastName");
    private static final By POSTAL_CODE = testId("postalCode");
    private static final By CONTINUE = testId("continue");
    private static final By FINISH = testId("finish");
    private static final By CONFIRMATION = testId("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillCustomerInfo(CustomerInfo info) {
        type(FIRST_NAME, info.firstName());
        type(LAST_NAME, info.lastName());
        type(POSTAL_CODE, info.postalCode());
        click(CONTINUE);
        return this;
    }

    public CheckoutPage finish() {
        click(FINISH);
        return this;
    }

    public String confirmation() {
        return textOf(CONFIRMATION);
    }
}
