package com.googlestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InventoryPage {
    WebDriver driver;
    WebDriverWait wait;

    private By backpackLink = By.xpath("//div[text()='Sauce Labs Backpack']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
        // Set up a wait of up to 10 seconds
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickBackpack() {
        // EXPLICIT WAIT: Wait until the element is actually clickable
        wait.until(ExpectedConditions.elementToBeClickable(backpackLink)).click();
    }
}