
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.example.pages.CheckoutPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutCancellationTest extends BaseTest {

    @Test
    public void verifyCheckoutCancellation() throws InterruptedException {

        // Create explicit wait
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Wait for Products page
        wait.until(ExpectedConditions.urlContains("inventory.html"));
        Thread.sleep(2000);

        // Create ProductsPage object
        ProductsPage productsPage = new ProductsPage(driver);

        // Add backpack to cart
        productsPage.addBackpackToCart();
        Thread.sleep(2000);

        // Verify cart badge
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("shopping_cart_badge")
                )
        );

        System.out.println("PASS: Backpack added to cart.");

        // Open shopping cart
        productsPage.openShoppingCart();

        wait.until(ExpectedConditions.urlContains("cart.html"));
        Thread.sleep(2000);

        // Verify backpack is in cart
        wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".cart_item .inventory_item_name"),
                        "Sauce Labs Backpack"
                )
        );

        System.out.println("PASS: Backpack verified in shopping cart.");

        // Click Checkout
        driver.findElement(By.id("checkout")).click();

        wait.until(
                ExpectedConditions.urlContains("checkout-step-one.html")
        );

        Thread.sleep(2000);

        // Create CheckoutPage object
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Cancel checkout
        checkoutPage.clickCancel();

        // Wait for return to shopping cart
        wait.until(ExpectedConditions.urlContains("cart.html"));

        Thread.sleep(2000);

        // Verify backpack is still in cart
        boolean backpackDisplayed = driver.findElement(
                By.className("inventory_item_name")
        ).getText().equals("Sauce Labs Backpack");

        Assert.assertTrue(
                backpackDisplayed,
                "Backpack was not found after cancelling checkout!"
        );

        System.out.println("PASS: Checkout cancelled successfully.");
        System.out.println("PASS: Backpack remains in shopping cart.");
    }
}
