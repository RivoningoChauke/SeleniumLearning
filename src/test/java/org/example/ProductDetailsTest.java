
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductDetailsTest extends BaseTest {

    @Test
    public void verifyProductDetails() throws InterruptedException {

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

        // Navigate to Sauce Labs Backpack details
        driver.get("https://www.saucedemo.com/inventory-item.html?id=4");

        // Wait for product details
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_name")
        ));

        Thread.sleep(2000);

        // Verify product name
        String productName = driver.findElement(
                By.className("inventory_details_name")
        ).getText();

        Assert.assertEquals(productName, "Sauce Labs Backpack");
        System.out.println("PASS: Product name verified.");

        // Verify product description
        String description = driver.findElement(
                By.className("inventory_details_desc")
        ).getText();

        Assert.assertFalse(description.isEmpty());
        System.out.println("PASS: Product description verified.");

        // Verify product price
        String price = driver.findElement(
                By.className("inventory_details_price")
        ).getText();

        Assert.assertFalse(price.isEmpty());
        System.out.println("PASS: Product price verified: " + price);

        // Verify Add to Cart button
        Assert.assertTrue(driver.findElement(
                By.id("add-to-cart")
        ).isDisplayed());

        System.out.println("PASS: Add to Cart button displayed.");

        Thread.sleep(2000);
    }
}
