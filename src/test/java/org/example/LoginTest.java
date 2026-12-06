
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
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

            // Perform login using page methods
            loginPage.enterUsername("standard_user");
            loginPage.enterPassword("secret_sauce");
            loginPage.clickLoginButton();

            System.out.println("Login actions completed successfully.");

        } finally {
            driver.quit();
        }
    }
}
