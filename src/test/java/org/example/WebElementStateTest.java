
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebElementStateTest {

    @Test
    public void verifyWebElementStates() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Locate username field
            WebElement username = driver.findElement(By.id("user-name"));

            // Locate password field
            WebElement password = driver.findElement(By.id("password"));

            // Locate login button
            WebElement loginButton = driver.findElement(By.id("login-button"));

            // Verify username is displayed
            Assert.assertTrue(username.isDisplayed());
            System.out.println("PASS: Username field is displayed.");

            // Verify password is displayed
            Assert.assertTrue(password.isDisplayed());
            System.out.println("PASS: Password field is displayed.");

            // Verify username is enabled
            Assert.assertTrue(username.isEnabled());
            System.out.println("PASS: Username field is enabled.");

            // Verify password is enabled
            Assert.assertTrue(password.isEnabled());
            System.out.println("PASS: Password field is enabled.");

            // Verify login button is enabled
            Assert.assertTrue(loginButton.isEnabled());
            System.out.println("PASS: Login button is enabled.");

        } finally {
            driver.quit();
        }
    }
}
