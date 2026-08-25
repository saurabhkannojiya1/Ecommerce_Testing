package com.project.SeleniumTestNGProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddToCart {

    private WebDriver driver;
    private WebDriverWait wait;

    // Add to Cart button
    private By addToCartButton =
            By.cssSelector("button[name='add']");

    // Constructor
    public AddToCart(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Check Add to Cart button
    public boolean isAddToCartButtonDisplayed() {

        return driver.findElements(addToCartButton).size() > 0;
    }

    // Click Add to Cart
    public void clickAddToCart() {

        wait.until(
                ExpectedConditions.elementToBeClickable(addToCartButton)
        ).click();
    }
}
