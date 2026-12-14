package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest extends BaseTest {

    @Test
    public void verifyAddToCart() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Create ProductsPage object
        ProductsPage productsPage = new ProductsPage(driver);

        // Add backpack to cart
        productsPage.addBackpackToCart();

        // Open shopping cart
        productsPage.openShoppingCart();

        // Verify backpack is displayed in cart
        boolean backpackDisplayed = driver.findElement(
                By.className("inventory_item_name")
        ).getText().equals("Sauce Labs Backpack");

        Assert.assertTrue(
                backpackDisplayed,
                "Backpack was not found in the shopping cart!"
        );

        System.out.println("PASS: Backpack added to cart.");
        System.out.println("PASS: Backpack verified in shopping cart.");
    }
}