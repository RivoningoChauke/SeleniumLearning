package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void verifyRemoveFromCart() {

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

        // Verify cart badge
        String cartCount = driver.findElement(
                By.className("shopping_cart_badge")
        ).getText();

        Assert.assertEquals(cartCount, "1");

        System.out.println("PASS: Backpack added to cart.");

        // Remove backpack
        driver.findElement(
                By.id("remove-sauce-labs-backpack")
        ).click();

        // Verify cart badge is no longer displayed
        boolean badgeDisplayed = !driver.findElements(
                By.className("shopping_cart_badge")
        ).isEmpty();

        Assert.assertFalse(
                badgeDisplayed,
                "Cart badge should disappear after removing the product."
        );

        System.out.println("PASS: Backpack removed from cart.");
    }
}