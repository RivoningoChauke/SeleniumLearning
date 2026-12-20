
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.example.pages.CartPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ContinueShoppingTest extends BaseTest {

    @Test
    public void verifyContinueShopping() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        wait.until(ExpectedConditions.urlContains("inventory.html"));
        Thread.sleep(2000);

        // Add product to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        Thread.sleep(2000);

        // Open shopping cart
        productsPage.openShoppingCart();

        wait.until(ExpectedConditions.urlContains("cart.html"));
        Thread.sleep(2000);

        // Click Continue Shopping
        CartPage cartPage = new CartPage(driver);
        cartPage.continueShopping();

        // Verify products page
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        String productsTitle = productsPage.getProductsTitle();

        Assert.assertEquals(productsTitle, "Products");

        System.out.println("PASS: Continue Shopping returned to the products page.");

        Thread.sleep(2000);
    }
}
