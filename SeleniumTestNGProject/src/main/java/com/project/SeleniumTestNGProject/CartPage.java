package com.project.SeleniumTestNGProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    private WebDriver driver;

    // Grey jacket in cart
    private By greyJacket = By.xpath(
            "//*[contains(normalize-space(.), 'Grey jacket')]"
    );

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Check if Grey jacket is displayed in cart
    public boolean isGreyJacketDisplayed() {

        return driver.findElements(greyJacket).size() > 0;
    }
}
