
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.example.pages.CartPage;
import org.example.pages.CheckoutPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutOverviewTest extends BaseTest {

    @Test
    public void verifyCheckoutOverview() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Pause for 2 seconds
        pause();

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        pause();

        // Add backpack to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        pause();

        // Open shopping cart
        productsPage.openShoppingCart();

        pause();

        // Proceed to checkout
        CartPage cartPage = new CartPage(driver);
        cartPage.clickCheckout();

        pause();

        // Enter checkout information
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerInformation(
                "Rivoningo",
                "Chauke",
                "1804"
        );

        pause();

        // Continue to checkout overview
        checkoutPage.clickContinue();

        pause();

        // Verify checkout overview page
        String currentUrl = driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains("checkout-step-two.html"),
                "Checkout overview page was not displayed."
        );

        System.out.println("PASS: Checkout overview page displayed.");

        // Verify product in order summary
        String productName = driver.findElement(
                By.className("inventory_item_name")
        ).getText();

        Assert.assertEquals(
                productName,
                "Sauce Labs Backpack",
                "Incorrect product displayed in checkout overview."
        );

        System.out.println("PASS: Backpack displayed in order summary.");

        pause();

        // Verify Finish button
        boolean finishButtonDisplayed = driver.findElement(
                By.id("finish")
        ).isDisplayed();

        Assert.assertTrue(
                finishButtonDisplayed,
                "Finish button was not displayed."
        );

        System.out.println("PASS: Finish button displayed.");
    }

    // Reusable 2-second pause
    private void pause() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
