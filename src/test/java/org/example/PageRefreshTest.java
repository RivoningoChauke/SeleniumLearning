
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class PageRefreshTest {

    @Test
    public void verifyPageRefresh() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Capture the original page title
            String originalTitle = driver.getTitle();

            System.out.println("Original title: " + originalTitle);

            // Enter valid login details
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.id("login-button"))
                    .click();

            // Verify successful login
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Login failed!"
            );

            // Refresh the page
            driver.navigate().refresh();

            // Verify the inventory page remains loaded
            Assert.assertTrue(
                    driver.getCurrentUrl().contains("inventory.html"),
                    "Page refresh failed!"
            );

            Assert.assertTrue(
                    driver.findElement(By.className("inventory_list")).isDisplayed()
            );

            System.out.println("PASS: Page refreshed successfully.");
            System.out.println("PASS: Inventory page is still displayed.");

        } finally {
            driver.quit();
        }
    }
}
