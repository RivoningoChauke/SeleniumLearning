package org.example;

import org.example.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifySuccessfulLogin() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Enter login credentials
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Verify successful login
        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "Login was unsuccessful!"
        );

        System.out.println("PASS: Login successful.");
        System.out.println("PASS: Inventory page displayed.");
    }
}