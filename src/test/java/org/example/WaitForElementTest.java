
package org.example;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WaitForElementTest {

    @Test
    public void verifyElementWait() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Enter valid login details
            driver.findElement(By.id("user-name"))
                    .sendKeys("standard_user");

            driver.findElement(By.id("password"))
                    .sendKeys("secret_sauce");

            driver.findElement(By.id("login-button"))
                    .click();

            // Create explicit wait
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // Wait until inventory list is visible
            WebElement inventoryList = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.className("inventory_list")
                    )
            );

            // Verify inventory list is displayed
            Assert.assertTrue(inventoryList.isDisplayed());

            System.out.println("PASS: Inventory page loaded successfully.");
            System.out.println("PASS: Explicit wait located the element.");

        } finally {
            driver.quit();
        }
    }
}
