package com.googlestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {
    WebDriver driver;

    // 1. Locators (The "Warehouse" for your elements)
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");

    // 2. Constructor (To pass the driver from the test to this page)
    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    // 3. Actions (Methods that represent what a user does)
    public void enterUsername(String user) {
        driver.findElement(usernameField).sendKeys(user);
    }

    public void enterPassword(String pass) {
        driver.findElement(passwordField).sendKeys(pass);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }

    // Locator for the error message container
    private By errorMessage = By.xpath("//h3[@data-test='error']");

    public String getErrorMessageText() {
        return driver.findElement(errorMessage).getText();
    }
}