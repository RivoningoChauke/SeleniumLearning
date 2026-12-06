
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void verifySuccessfulLogin() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Create LoginPage object
            LoginPage loginPage = new LoginPage(driver);

            // Perform login
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLoginButton();

            // Verify successful login
            String currentUrl = driver.getCurrentUrl();

            Assert.assertTrue(
                    currentUrl.contains("inventory.html"),
                    "Login failed! Inventory page was not displayed."
            );

            System.out.println("PASS: Login successful.");
            System.out.println("PASS: Inventory page displayed.");

        } finally {
            driver.quit();
        }
    }
}
