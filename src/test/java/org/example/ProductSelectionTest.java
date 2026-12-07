
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductSelectionTest {

    @Test
    public void verifyProductSelection() {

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

            // Verify backpack is displayed
            boolean productExists =
                    productsPage.isProductDisplayed("Sauce Labs Backpack");

            Assert.assertTrue(
                    productExists,
                    "Sauce Labs Backpack was not found."
            );

            System.out.println("PASS: Backpack is displayed.");

            // Select backpack
            productsPage.selectProduct("Sauce Labs Backpack");

            // Verify product details page
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory-item.html"),
                    "Product details page was not opened."
            );

            System.out.println("PASS: Backpack selected successfully.");
            System.out.println("PASS: Product details page opened.");

        } finally {
            driver.quit();
        }
    }
}
