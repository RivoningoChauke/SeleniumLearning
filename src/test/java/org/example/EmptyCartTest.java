package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmptyCartTest extends BaseTest {

    @Test
    public void verifyEmptyCart() {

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

        // Remove backpack from cart
        driver.findElement(
                By.id("remove-sauce-labs-backpack")
        ).click();

        // Verify cart is empty
        boolean productDisplayed = !driver.findElements(
                By.className("cart_item")
        ).isEmpty();

        Assert.assertFalse(
                productDisplayed,
                "Shopping cart should be empty!"
        );

        // Verify cart badge is gone
        boolean badgeDisplayed = !driver.findElements(
                By.className("shopping_cart_badge")
        ).isEmpty();

        Assert.assertFalse(
                badgeDisplayed,
                "Cart badge should not be displayed!"
        );

        System.out.println("PASS: Shopping cart is empty.");
        System.out.println("PASS: Cart badge is no longer displayed.");
    }
}