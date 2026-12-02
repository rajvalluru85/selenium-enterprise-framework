package com.rajvalluru.selenium.pages;

import com.rajvalluru.selenium.config.Config;
import com.rajvalluru.selenium.data.Credentials;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    private static final By USERNAME = testId("username");
    private static final By PASSWORD = testId("password");
    private static final By LOGIN_BUTTON = testId("login-button");
    private static final By ERROR = testId("error");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(Config.baseUrl());
        return this;
    }

    public InventoryPage loginAs(Credentials credentials) {
        submit(credentials);
        return new InventoryPage(driver);
    }

    public LoginPage loginExpectingFailure(Credentials credentials) {
        submit(credentials);
        return this;
    }

    public String errorMessage() {
        return textOf(ERROR);
    }

    private void submit(Credentials credentials) {
        type(USERNAME, credentials.username());
        type(PASSWORD, credentials.password());
        click(LOGIN_BUTTON);
    }
}
