package com.project.SeleniumTestNGProject;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void addProductToCartTest() {

        // Open Login page
        driver.get("https://sauce-demo.myshopify.com/account/login");

        // Login
        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "YOUR_EMAIL",
                "YOUR_PASSWORD"
        );

        // Open Home page
        driver.get("https://sauce-demo.myshopify.com/");

        // Create HomePage object
        HomePage homePage = new HomePage(driver);

        // Select Grey jacket
        homePage.clickGreyJacket();

        // Create AddToCart object
        AddToCart addToCart = new AddToCart(driver);

        // Verify Add to Cart button
        Assert.assertTrue(
                addToCart.isAddToCartButtonDisplayed(),
                "Add to Cart button is not displayed"
        );

        // Click Add to Cart
        addToCart.clickAddToCart();

        // Open Cart
        driver.get("https://sauce-demo.myshopify.com/cart");

        // Create CartPage object
        CartPage cartPage = new CartPage(driver);

        // Verify Grey jacket is in cart
        Assert.assertTrue(
                cartPage.isGreyJacketDisplayed(),
                "Grey jacket was not added to cart"
        );

        System.out.println("Grey jacket successfully added to cart!");
    }
}
