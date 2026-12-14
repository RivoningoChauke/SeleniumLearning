package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSelectionTest extends BaseTest {

    @Test
    public void verifyProductSelection() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Create ProductsPage object
        ProductsPage productsPage = new ProductsPage(driver);

        // Verify backpack is displayed
        boolean productExists =
                productsPage.isProductDisplayed("Sauce Labs Backpack");

        Assert.assertTrue(
                productExists,
                "Sauce Labs Backpack was not found."
        );

        System.out.println("PASS: Backpack is displayed.");

        // Select backpack
        productsPage.selectProduct("Sauce Labs Backpack");

        // Verify product details page
        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("inventory-item"),
                "Product details page did not open."
        );

        System.out.println("PASS: Product details page opened.");
    }
}