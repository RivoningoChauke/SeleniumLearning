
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

        // Step 1: Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Step 2: Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        wait.until(ExpectedConditions.urlContains("inventory.html"));
        Thread.sleep(2000);

        // Step 3: Navigate directly to Backpack details
        driver.get("https://www.saucedemo.com/inventory-item.html?id=4");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_name")
        ));

        Thread.sleep(2000);

        // Step 4: Verify product name
        String productName = driver.findElement(
                By.className("inventory_details_name")
        ).getText();

        Assert.assertEquals(productName, "Sauce Labs Backpack");

        System.out.println("PASS: Product details page opened.");

        // Step 5: Click Add to Cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart")
        )).click();

        Thread.sleep(2000);

        // Step 6: Diagnose the button after clicking
        System.out.println("Current URL: " + driver.getCurrentUrl());

        System.out.println("Button text: " +
                driver.findElement(By.id("add-to-cart")).getText());

        System.out.println("Remove button count: " +
                driver.findElements(By.id("remove")).size());

        System.out.println("Cart badge count: " +
                driver.findElements(By.className("shopping_cart_badge")).size());
    }
}
