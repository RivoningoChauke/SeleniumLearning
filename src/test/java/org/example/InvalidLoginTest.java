
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void verifyInvalidLogin() {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Enter invalid login details
        loginPage.enterUsername("wrong_user");
        loginPage.enterPassword("wrong_password");
        loginPage.clickLoginButton();

        // Capture the error message
        String errorMessage = driver.findElement(
                By.cssSelector("[data-test='error']")
        ).getText();

        System.out.println("Error message: " + errorMessage);

        // Verify the error message
        Assert.assertTrue(
                errorMessage.contains(
                        "Username and password do not match any user in this service"
                ),
                "Invalid login error message was not displayed!"
        );

        System.out.println("PASS: Invalid login error verified.");
    }
}
