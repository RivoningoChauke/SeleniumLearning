
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest {

    @Test
    public void verifyInvalidLogin() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Create LoginPage object
            LoginPage loginPage = new LoginPage(driver);

            // Enter invalid credentials
            loginPage.enterUsername("wrong_user");
            loginPage.enterPassword("wrong_password");
            loginPage.clickLoginButton();

            // Capture error message
            String errorMessage = driver.findElement(
                    By.cssSelector("[data-test='error']")
            ).getText();

            System.out.println("Error message: " + errorMessage);

            // Verify error message
            Assert.assertTrue(
                    errorMessage.contains(
                            "Username and password do not match"
                    ),
                    "Expected invalid login error was not displayed."
            );

            System.out.println("PASS: Invalid login error verified.");

        } finally {
            driver.quit();
        }
    }
}
