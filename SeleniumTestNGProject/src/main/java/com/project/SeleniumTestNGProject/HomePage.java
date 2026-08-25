package com.project.SeleniumTestNGProject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // My Cart
    private By cartLink = By.xpath(
            "//a[contains(normalize-space(.), 'My Cart')]"
    );

    // Products
    private By greyJacket = By.xpath(
            "//a[contains(normalize-space(.), 'Grey jacket')]"
    );

    private By noirJacket = By.xpath(
            "//a[contains(normalize-space(.), 'Noir jacket')]"
    );

    private By stripedTop = By.xpath(
            "//a[contains(normalize-space(.), 'Striped top')]"
    );

    // Constructor
    public HomePage(WebDriver driver) {
        this.setDriver(driver);
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void clickGreyJacket() {
        wait.until(ExpectedConditions.elementToBeClickable(greyJacket))
                .click();
    }

    public void clickNoirJacket() {
        wait.until(ExpectedConditions.elementToBeClickable(noirJacket))
                .click();
    }

    public void clickStripedTop() {
        wait.until(ExpectedConditions.elementToBeClickable(stripedTop))
                .click();
    }

    public void clickCart() {
        wait.until(ExpectedConditions.elementToBeClickable(cartLink))
                .click();
    }

	public WebDriver getDriver() {
		return driver;
	}

	public void setDriver(WebDriver driver) {
		this.driver = driver;
	}
}
