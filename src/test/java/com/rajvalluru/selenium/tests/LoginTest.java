package com.rajvalluru.selenium.tests;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import com.rajvalluru.selenium.base.BaseTest;
import com.rajvalluru.selenium.data.Credentials;
import com.rajvalluru.selenium.pages.LoginPage;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void standardUserLandsOnProductList() {
        String title = new LoginPage(driver()).open().loginAs(Credentials.STANDARD).title();
        assertEquals(title, "Products");
    }

    @Test
    public void lockedOutUserSeesExplicitError() {
        String error = new LoginPage(driver()).open().loginExpectingFailure(Credentials.LOCKED_OUT).errorMessage();
        assertTrue(error.contains("locked out"), "Unexpected error: " + error);
    }

    @Test
    public void wrongPasswordIsRejected() {
        Credentials wrong = new Credentials(Credentials.STANDARD.username(), "wrong");
        String error = new LoginPage(driver()).open().loginExpectingFailure(wrong).errorMessage();
        assertTrue(error.contains("do not match"), "Unexpected error: " + error);
    }
}
