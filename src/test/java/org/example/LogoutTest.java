
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LogoutTest {

    @Test
    public void verifySuccessfulLogout() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Log in using Page Object Model
            LoginPage loginPage = new LoginPage(driver);
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLoginButton();

            // Wait for inventory page
            WebDriverWait wait = new WebDriverWait(
                    driver, Duration.ofSeconds(10)
            );

            wait.until(ExpectedConditions.urlContains("inventory.html"));

            System.out.println("PASS: Login successful.");

            // Open the menu
            driver.findElement(By.id("react-burger-menu-btn")).click();

            // Wait for logout link
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.id("logout_sidebar_link")
            ));

            // Click logout
            driver.findElement(By.id("logout_sidebar_link")).click();

            // Verify return to login page
            wait.until(ExpectedConditions.urlToBe(
                    "https://www.saucedemo.com/"
            ));

            Assert.assertTrue(
                    driver.findElement(By.id("login-button")).isDisplayed(),
                    "Login button was not displayed after logout."
            );

            System.out.println("PASS: Logout successful.");
            System.out.println("PASS: User returned to login page.");

        } finally {
            driver.quit();
        }
    }
}
