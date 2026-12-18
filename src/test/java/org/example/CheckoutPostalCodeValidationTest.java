
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class CheckoutPostalCodeValidationTest extends BaseTest {

    @Test
    public void verifyPostalCodeRequired() throws InterruptedException {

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
        WebElement cartBadge = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("shopping_cart_badge")
                )
        );

        Assert.assertEquals(cartBadge.getText(), "1");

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
        WebElement checkoutButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("checkout")
                )
        );

        checkoutButton.click();
        Thread.sleep(2000);

        // Enter first name and last name, leave postal code blank
        driver.findElement(By.id("first-name")).sendKeys("Rivoningo");
        driver.findElement(By.id("last-name")).sendKeys("Chauke");

        // Click Continue
        driver.findElement(By.id("continue")).click();

        // Wait for validation error
        WebElement errorMessage = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("[data-test='error']")
                )
        );

        // Verify postal code validation message
        Assert.assertTrue(
                errorMessage.getText().contains("Postal Code is required"),
                "Expected postal code validation message was not displayed!"
        );

        System.out.println("PASS: Postal code validation message displayed.");
    }
}

