package com.project.SeleniumTestNGProject;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void loginTest() {

        driver.get("https://sauce-demo.myshopify.com/account/login");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.login(
                "YOUR_EMAIL",
                "YOUR_PASSWORD"
        );
    }
}
