
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class ProductDetailsNavigationTest extends BaseTest {

    @Test
    public void verifyBackToProductsNavigation() throws InterruptedException {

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

        // Open product details page
        driver.get("https://www.saucedemo.com/inventory-item.html?id=4");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.className("inventory_details_name")
        ));

        Thread.sleep(2000);

        // Click Back to Products
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("back-to-products")
        )).click();

        Thread.sleep(2000);

        // Verify navigation back to products page
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "User was not returned to the products page."
        );

        System.out.println("PASS: Successfully returned to the products page.");
    }
}
