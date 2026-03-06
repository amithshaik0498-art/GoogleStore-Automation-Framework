package com.googlestore.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage {
    WebDriver driver;

    // Advanced XPath: Finding an element by its exact text (Common in interviews!)
    private By backpackLink = By.xpath("//div[text()='Sauce Labs Backpack']");

    public InventoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickBackpack() {
        driver.findElement(backpackLink).click();
    }
}