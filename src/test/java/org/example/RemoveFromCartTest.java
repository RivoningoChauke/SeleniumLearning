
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

public class RemoveFromCartTest extends BaseTest {

    @Test
    public void verifyRemoveFromCart() {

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

        // Wait for Products page to load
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

        // Verify cart badge
        String cartCount = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.className("shopping_cart_badge")
                )
        ).getText();

        Assert.assertEquals(cartCount, "1");

        System.out.println("PASS: Backpack added to cart.");

        // Wait for Remove button and remove backpack
        WebElement removeButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.id("remove-sauce-labs-backpack")
                )
        );

        removeButton.click();

        // Verify cart badge disappears
        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        By.className("shopping_cart_badge")
                )
        );

        Assert.assertTrue(
                driver.findElements(
                        By.className("shopping_cart_badge")
                ).isEmpty(),
                "Cart badge should disappear after removing the product."
        );

        System.out.println("PASS: Backpack removed from cart.");
    }
}
