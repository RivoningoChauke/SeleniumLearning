
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginErrorMessageTest {

    @Test
    public void verifyInvalidLoginErrorMessage() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Enter incorrect username
            driver.findElement(By.id("user-name"))
                    .sendKeys("wrong_user");

            // Enter incorrect password
            driver.findElement(By.id("password"))
                    .sendKeys("wrong_password");

            // Click login
            driver.findElement(By.id("login-button"))
                    .click();

            // Locate error message
            WebElement errorMessage =
                    driver.findElement(By.cssSelector(
                            "[data-test='error']"));

            // Get error message text
            String actualMessage = errorMessage.getText();

            System.out.println("Error message: " + actualMessage);

            // Verify error message
            Assert.assertTrue(errorMessage.isDisplayed());

            Assert.assertEquals(
                    actualMessage,
                    "Epic sadface: Username and password do not match any user in this service"
            );

            System.out.println("PASS: Invalid login error message verified.");

        } finally {
            driver.quit();
        }
    }
}
