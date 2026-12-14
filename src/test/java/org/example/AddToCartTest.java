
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

public class AddToCartTest extends BaseTest {

    @Test
    public void verifyAddToCart() {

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

        // Create ProductsPage object
        ProductsPage productsPage = new ProductsPage(driver);

        // Wait for backpack button and add product
        WebElement addButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("add-to-cart-sauce-labs-backpack")
                )
        );

        addButton.click();

        System.out.println("PASS: Backpack added to cart.");

        // Wait for shopping cart link and open cart
        WebElement cartLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.className("shopping_cart_link")
                )
        );

        cartLink.click();

        // Wait for shopping cart page
        wait.until(ExpectedConditions.urlContains("cart.html"));

        // Wait until backpack appears in cart
        boolean backpackDisplayed = wait.until(
                ExpectedConditions.textToBePresentInElementLocated(
                        By.cssSelector(".cart_item .inventory_item_name"),
                        "Sauce Labs Backpack"
                )
        );

        // Verify backpack is displayed
        Assert.assertTrue(
                backpackDisplayed,
                "Backpack was not found in the shopping cart!"
        );

        System.out.println("PASS: Backpack verified in shopping cart.");
    }
}
