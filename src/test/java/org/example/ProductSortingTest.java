
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class ProductSortingTest extends BaseTest {

    @Test
    public void verifyProductsSortedAlphabetically() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        pause();

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        pause();

        // Select alphabetical sorting (A to Z)
        Select sortDropdown = new Select(
                driver.findElement(By.className("product_sort_container"))
        );

        sortDropdown.selectByValue("az");
        pause();

        // Get displayed product names
        List<WebElement> products = driver.findElements(
                By.className("inventory_item_name")
        );

        String firstProduct = products.get(0).getText();
        String lastProduct = products.get(products.size() - 1).getText();

        // Verify alphabetical order
        Assert.assertEquals(
                firstProduct,
                "Sauce Labs Backpack",
                "First product is incorrect."
        );

        Assert.assertEquals(
                lastProduct,
                "Test.allTheThings() T-Shirt (Red)",
                "Last product is incorrect."
        );

        System.out.println("PASS: Products sorted from A to Z.");
        System.out.println("First product: " + firstProduct);
        System.out.println("Last product: " + lastProduct);
    }

    // Two-second pause
    private void pause() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
    }
}
