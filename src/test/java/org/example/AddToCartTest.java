
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AddToCartTest {

    @Test
    public void verifyAddToCart() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Login
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLoginButton();

            // Create ProductsPage object
            ProductsPage productsPage = new ProductsPage(driver);

            // Add backpack to cart
            productsPage.addBackpackToCart();

            System.out.println("PASS: Backpack added to cart.");

            // Open shopping cart
            productsPage.openShoppingCart();

            // Verify cart page
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("cart.html"),
                    "Shopping cart page did not open."
            );

            // Verify backpack is in cart
            Assert.assertTrue(
                    driver.getPageSource().contains("Sauce Labs Backpack"),
                    "Backpack was not found in the shopping cart."
            );

            System.out.println("PASS: Shopping cart opened.");
            System.out.println("PASS: Backpack verified in cart.");

        } finally {
            driver.quit();
        }
    }
}
