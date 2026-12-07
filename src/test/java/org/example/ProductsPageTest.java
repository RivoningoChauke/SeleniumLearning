
package org.example;

import org.example.pages.LoginPage;
import org.example.pages.ProductsPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductsPageTest {

    @Test
    public void verifyProductsPage() {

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

            // Verify products page title
            String title = productsPage.getProductsTitle();

            System.out.println("Page title: " + title);

            Assert.assertEquals(title, "Products");

            // Verify number of products
            int productCount = productsPage.getProductCount();

            System.out.println("Products displayed: " + productCount);

            Assert.assertEquals(productCount, 6);

            System.out.println("PASS: Products page verified.");

        } finally {
            driver.quit();
        }
    }
}
