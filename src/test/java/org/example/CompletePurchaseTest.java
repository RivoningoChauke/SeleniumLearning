
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.example.pages.CartPage;
import org.example.pages.CheckoutPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CompletePurchaseTest extends BaseTest {

    @Test
    public void verifySuccessfulPurchase() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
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

        // Enter customer information
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        checkoutPage.enterCustomerInformation(
                "Rivoningo",
                "Chauke",
                "1804"
        );
        pause();

        // Continue to order overview
        checkoutPage.clickContinue();
        pause();

        // Verify checkout overview
        Assert.assertTrue(
                driver.getCurrentUrl().contains("checkout-step-two.html"),
                "Checkout overview page was not displayed."
        );

        System.out.println("PASS: Checkout overview displayed.");

        // Click Finish to complete purchase
        checkoutPage.clickFinish();
        pause();

        // Verify order confirmation
        String confirmationMessage =
                checkoutPage.getConfirmationMessage();

        Assert.assertEquals(
                confirmationMessage,
                "Thank you for your order!",
                "Order confirmation message was incorrect."
        );

        System.out.println("PASS: Order completed successfully!");
        System.out.println("PASS: Confirmation message verified.");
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
