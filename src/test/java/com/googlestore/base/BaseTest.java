package com.googlestore.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    // This 'driver' object is what actually controls the browser
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // 1. Create ChromeOptions to handle browser-level popups
        ChromeOptions options = new ChromeOptions();

        // Disable the "Save Password" and "Autofill" popups
        options.addArguments("--disable-save-password-bubble");
        options.addArguments("--incognito"); // Incognito is cleaner for testing

        // 2. Launch Chrome with these options
        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }

    @AfterMethod
    public void tearDown() {
        // This closes the browser after the test is finished
        if (driver != null) {
            driver.quit();
        }
    }
}