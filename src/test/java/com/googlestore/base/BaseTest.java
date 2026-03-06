package com.googlestore.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import java.time.Duration;

public class BaseTest {
    // This 'driver' object is what actually controls the browser
    protected WebDriver driver;

    @BeforeMethod
    public void setUp() {
        // This command launches the Chrome browser
        driver = new ChromeDriver();

        // Settings to make testing smoother
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        // This is the URL of our practice project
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