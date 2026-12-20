package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductDetailsCartButtonToggleTest extends BaseTest {

    @Test
    public void verifyProductDetailsCartButtonToggle() throws InterruptedException {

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

        // Open Sauce Labs Backpack details
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("item_4_title_link")
        )).click();

        // Verify product details page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_name")
        ));

        Thread.sleep(2000);

        // Add product to cart
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("add-to-cart")
        )).click();

        // Verify button changes to Remove
        String buttonText = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.id("remove")
                )
        ).getText();

        Assert.assertEquals(buttonText, "Remove");
        System.out.println("PASS: Button changed to Remove.");

        // Verify cart badge
        String cartCount = driver.findElement(
                By.className("shopping_cart_badge")
        ).getText();

        Assert.assertEquals(cartCount, "1");
        System.out.println("PASS: Cart badge displays 1.");

        Thread.sleep(2000);
    }
}