
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductSortingTest extends BaseTest {

    @Test
    public void verifyProductsSortedAtoZ() throws InterruptedException {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Thread.sleep(2000);

        // Select A to Z sorting
        Select sortDropdown = new Select(
                driver.findElement(By.className("product_sort_container"))
        );

        sortDropdown.selectByValue("az");
        Thread.sleep(2000);

        // Get product names
        List<WebElement> productElements = driver.findElements(
                By.className("inventory_item_name")
        );

        List<String> actualNames = new ArrayList<>();

        for (WebElement product : productElements) {
            actualNames.add(product.getText());
        }

        // Create expected sorted list
        List<String> expectedNames = new ArrayList<>(actualNames);
        Collections.sort(expectedNames);

        // Verify sorting
        Assert.assertEquals(
                actualNames,
                expectedNames,
                "Products are not sorted alphabetically!"
        );

        System.out.println("PASS: Products sorted from A to Z.");
        System.out.println("First product: " + actualNames.get(0));
        System.out.println("Last product: " +
                actualNames.get(actualNames.size() - 1));
    }

    @Test
    public void verifyProductsSortedByPriceLowToHigh()
            throws InterruptedException {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Thread.sleep(2000);

        // Select price low to high
        Select sortDropdown = new Select(
                driver.findElement(By.className("product_sort_container"))
        );

        sortDropdown.selectByValue("lohi");
        Thread.sleep(2000);

        // Get displayed product prices
        List<WebElement> priceElements = driver.findElements(
                By.className("inventory_item_price")
        );

        List<Double> actualPrices = new ArrayList<>();

        for (WebElement price : priceElements) {
            actualPrices.add(
                    Double.parseDouble(price.getText().replace("$", ""))
            );
        }

        // Create expected sorted list
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        Collections.sort(expectedPrices);

        // Verify sorting
        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Products are not sorted from lowest to highest price!"
        );

        System.out.println("PASS: Products sorted by price (low to high).");
        System.out.println("Lowest price: $" + actualPrices.get(0));
        System.out.println("Highest price: $" +
                actualPrices.get(actualPrices.size() - 1));
    }
    @Test
    public void verifyProductsSortedZtoA() throws InterruptedException {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Thread.sleep(2000);

        // Select Z to A sorting
        Select sortDropdown = new Select(
                driver.findElement(By.className("product_sort_container"))
        );

        sortDropdown.selectByValue("za");
        Thread.sleep(2000);

        // Get product names
        List<WebElement> productElements = driver.findElements(
                By.className("inventory_item_name")
        );

        List<String> actualNames = new ArrayList<>();

        for (WebElement product : productElements) {
            actualNames.add(product.getText());
        }

        // Create expected reverse alphabetical order
        List<String> expectedNames = new ArrayList<>(actualNames);
        expectedNames.sort(Collections.reverseOrder());

        // Verify sorting
        Assert.assertEquals(
                actualNames,
                expectedNames,
                "Products are not sorted from Z to A!"
        );

        System.out.println("PASS: Products sorted from Z to A.");
        System.out.println("First product: " + actualNames.get(0));
        System.out.println("Last product: " +
                actualNames.get(actualNames.size() - 1));
    }
    @Test
    public void verifyProductsSortedByPriceHighToLow()
            throws InterruptedException {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Thread.sleep(2000);

        // Select price high to low
        Select sortDropdown = new Select(
                driver.findElement(By.className("product_sort_container"))
        );

        sortDropdown.selectByValue("hilo");
        Thread.sleep(2000);

        // Get product prices
        List<WebElement> priceElements = driver.findElements(
                By.className("inventory_item_price")
        );

        List<Double> actualPrices = new ArrayList<>();

        for (WebElement price : priceElements) {
            actualPrices.add(
                    Double.parseDouble(price.getText().replace("$", ""))
            );
        }

        // Create expected descending order
        List<Double> expectedPrices = new ArrayList<>(actualPrices);
        expectedPrices.sort(Collections.reverseOrder());

        // Verify sorting
        Assert.assertEquals(
                actualPrices,
                expectedPrices,
                "Products are not sorted from highest to lowest price!"
        );

        System.out.println("PASS: Products sorted by price (high to low).");
        System.out.println("Highest price: $" + actualPrices.get(0));
        System.out.println("Lowest price: $" +
                actualPrices.get(actualPrices.size() - 1));
    }
}
