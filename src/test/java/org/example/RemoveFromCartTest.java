
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RemoveFromCartTest {

    @Test
    public void verifyRemoveFromCart() {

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

            // Verify backpack is in cart
            Assert.assertTrue(
                    driver.getPageSource().contains("Sauce Labs Backpack"),
                    "Backpack was not added to cart."
            );

            System.out.println("PASS: Backpack added to cart.");

            // Remove backpack
            driver.findElement(
                    org.openqa.selenium.By.id("remove-sauce-labs-backpack")
            ).click();

            // Verify backpack is removed
            Assert.assertFalse(
                    driver.getPageSource().contains("Sauce Labs Backpack"),
                    "Backpack was not removed from cart."
            );

            System.out.println("PASS: Backpack removed successfully.");

        } finally {
            driver.quit();
        }
    }
}
