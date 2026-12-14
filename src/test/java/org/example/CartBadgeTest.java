package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartBadgeTest extends BaseTest {

    @Test
    public void verifyCartBadgeCount() {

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

        // Get cart badge count
        String cartCount = driver.findElement(
                By.className("shopping_cart_badge")
        ).getText();

        // Verify cart badge count
        Assert.assertEquals(
                cartCount,
                "1",
                "Cart badge count should be 1."
        );

        System.out.println("PASS: Cart badge displays 1.");
    }
}