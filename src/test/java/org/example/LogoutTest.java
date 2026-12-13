
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LogoutTest extends BaseTest {

    @Test
    public void verifySuccessfulLogout() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        // Wait for the inventory page
        WebDriverWait wait = new WebDriverWait(
                driver, Duration.ofSeconds(10)
        );

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        System.out.println("PASS: Login successful.");

        // Open the navigation menu
        driver.findElement(By.id("react-burger-menu-btn")).click();

        // Wait for logout link and click it
        wait.until(ExpectedConditions.elementToBeClickable(
                By.id("logout_sidebar_link")
        )).click();

        // Verify return to login page
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.id("login-button")
        ));

        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"),
                "User was not returned to the login page!"
        );

        System.out.println("PASS: Logout successful.");
        System.out.println("PASS: User returned to login page.");
    }
}
