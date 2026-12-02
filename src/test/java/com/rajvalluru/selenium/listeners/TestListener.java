package com.rajvalluru.selenium.listeners;

import com.rajvalluru.selenium.driver.DriverFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestListener;
import org.testng.ITestResult;

/** Saves a screenshot to target/screenshots whenever a test fails. */
public class TestListener implements ITestListener {

    @Override
    public void onTestFailure(ITestResult result) {
        try {
            byte[] png = ((TakesScreenshot) DriverFactory.get()).getScreenshotAs(OutputType.BYTES);
            Path dir = Path.of("target", "screenshots");
            Files.createDirectories(dir);
            String name = result.getTestClass().getName() + "." + result.getMethod().getMethodName() + ".png";
            Files.write(dir.resolve(name), png);
        } catch (Exception e) {
            System.err.println("Could not capture screenshot: " + e.getMessage());
        }
    }
}
