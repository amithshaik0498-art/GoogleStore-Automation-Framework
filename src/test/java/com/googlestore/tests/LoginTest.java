package com.googlestore.tests;

import com.googlestore.base.BaseTest;
import com.googlestore.pages.InventoryPage;
import com.googlestore.pages.LoginPage;
//import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void verifyLogin() {
        // Initialize the Page Object
        LoginPage loginPage = new LoginPage(driver);

        // Use the methods from the Page Object (Much cleaner!)
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // VALIDATION
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "Login failed!");
    }

    @Test
    public void verifyInvalidLogin() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("locked_out_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        // 1. Verify we are still on the login page (URL should NOT change)
        Assert.assertFalse(driver.getCurrentUrl().contains("inventory.html"), "Error: User was able to login with a locked account!");

        // 2. Verify the specific error message text (Validation from your PDF)
        String actualError = loginPage.getErrorMessageText();
        String expectedError = "Epic sadface: Sorry, this user has been locked out.";

        Assert.assertEquals(actualError, expectedError, "The error message text is incorrect!");
    }

    @Test
    public void verifyProductClick() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();

        InventoryPage inventoryPage = new InventoryPage(driver);
        inventoryPage.clickBackpack();

        // EXPERT FIX: Wait for the URL to contain the product path
        // This gives the browser time to finish the transition
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("inventory-item.html"));

        // Validation
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory-item.html"), "Product page did not open!");
    }
}