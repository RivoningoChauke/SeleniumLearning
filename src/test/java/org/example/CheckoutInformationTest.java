
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.example.pages.CartPage;
import org.example.pages.CheckoutPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutInformationTest extends BaseTest {

    @Test
    public void verifyCheckoutInformation() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Wait so we can observe the browser
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        // Add backpack to cart
        ProductsPage productsPage = new ProductsPage(driver);
        productsPage.addBackpackToCart();

        // Open shopping cart
        productsPage.openShoppingCart();

        // Verify current page
        System.out.println("Current URL: " + driver.getCurrentUrl());
        System.out.println("Current page title: " + driver.getTitle());

        // Wait
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        // Click checkout
        CartPage cartPage = new CartPage(driver);

        Assert.assertTrue(
                cartPage.isProductDisplayed("Sauce Labs Backpack"),
                "Backpack was not found in cart."
        );

        cartPage.clickCheckout();

        // Enter customer information
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        checkoutPage.enterCustomerInformation(
                "Rivoningo",
                "Chauke",
                "1818"
        );

        // Verify checkout information was entered
        Assert.assertEquals(
                driver.findElement(
                        org.openqa.selenium.By.id("first-name")
                ).getAttribute("value"),
                "Rivoningo"
        );

        Assert.assertEquals(
                driver.findElement(
                        org.openqa.selenium.By.id("last-name")
                ).getAttribute("value"),
                "Chauke"
        );

        Assert.assertEquals(
                driver.findElement(
                        org.openqa.selenium.By.id("postal-code")
                ).getAttribute("value"),
                "1818"
        );

        System.out.println("PASS: Checkout information entered successfully.");

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
