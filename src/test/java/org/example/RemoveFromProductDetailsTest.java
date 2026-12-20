
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class RemoveFromProductDetailsTest extends BaseTest {

    @Test
    public void verifyRemoveProductFromDetailsPage() throws InterruptedException {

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

        // Open Sauce Labs Backpack details page
        driver.get("https://www.saucedemo.com/inventory-item.html?id=4");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_name")
        ));

        Thread.sleep(2000);

        System.out.println("PASS: Product details page opened.");

        // Verify product name
        String productName = driver.findElement(
                By.className("inventory_details_name")
        ).getText();

        Assert.assertEquals(productName, "Sauce Labs Backpack");

        // Click Add to Cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart")
        )).click();

        Thread.sleep(2000);

        // Diagnostic checks
        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println("Remove button count: " +
                driver.findElements(By.id("remove")).size());

        System.out.println("Add to cart button count: " +
                driver.findElements(By.id("add-to-cart")).size());

        System.out.println("Cart badge count: " +
                driver.findElements(By.className("shopping_cart_badge")).size());

        // Verify the product was added
        Assert.assertTrue(
                driver.findElements(By.id("remove")).size() > 0,
                "Remove button did not appear after adding the product."
        );

        System.out.println("PASS: Product added to cart.");

        // Click Remove
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("remove")
        )).click();

        Thread.sleep(2000);

        // Verify Add to Cart button appears again
        Assert.assertTrue(
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.id("add-to-cart")
                )).isDisplayed(),
                "Add to Cart button did not reappear."
        );

        System.out.println("PASS: Product removed from details page.");

        // Verify cart badge disappears
        Assert.assertTrue(
                driver.findElements(By.className("shopping_cart_badge")).isEmpty(),
                "Cart badge is still displayed after removing the product."
        );

        System.out.println("PASS: Cart badge disappeared.");

        Thread.sleep(2000);
    }
}
