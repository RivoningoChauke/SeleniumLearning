
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CartBadgeTest {

    @Test
    public void verifyCartBadgeCount() {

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

            // Get cart badge count
            String badgeCount = productsPage.getCartBadgeCount();

            System.out.println("Cart badge count: " + badgeCount);

            // Verify badge count
            Assert.assertEquals(badgeCount, "1",
                    "Cart badge count is incorrect!");

            System.out.println("PASS: Cart badge displays 1.");

        } finally {
            driver.quit();
        }
    }
}
