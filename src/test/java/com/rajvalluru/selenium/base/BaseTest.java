package com.rajvalluru.selenium.base;

import com.rajvalluru.selenium.data.Credentials;
import com.rajvalluru.selenium.driver.DriverFactory;
import com.rajvalluru.selenium.pages.InventoryPage;
import com.rajvalluru.selenium.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

/** One fresh browser per test method. Safe under parallel execution because the driver is thread-local. */
public abstract class BaseTest {

    @BeforeMethod(alwaysRun = true)
    public void setUp() {
        DriverFactory.start();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quit();
    }

    protected WebDriver driver() {
        return DriverFactory.get();
    }

    protected InventoryPage loginAsStandardUser() {
        return new LoginPage(driver()).open().loginAs(Credentials.STANDARD);
    }
}
