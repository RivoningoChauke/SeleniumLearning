
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EmptyCartTest {

    @Test
    public void verifyEmptyCart() {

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

            // Open shopping cart
            productsPage.openShoppingCart();

            // Remove backpack
            driver.findElement(
                    By.id("remove-sauce-labs-backpack")
            ).click();

            // Verify cart is empty
            Assert.assertTrue(
                    driver.findElements(
                            By.className("cart_item")
                    ).isEmpty(),
                    "Shopping cart should be empty."
            );

            // Verify cart badge is no longer displayed
            Assert.assertTrue(
                    driver.findElements(
                            By.className("shopping_cart_badge")
                    ).isEmpty(),
                    "Cart badge should not be displayed."
            );

            System.out.println("PASS: Shopping cart is empty.");
            System.out.println("PASS: Cart badge is no longer displayed.");

        } finally {
            driver.quit();
        }
    }
}
