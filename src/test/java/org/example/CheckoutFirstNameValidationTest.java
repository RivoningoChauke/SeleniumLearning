
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class CheckoutFirstNameValidationTest extends BaseTest {

    @Test
    public void verifyFirstNameIsRequired() throws InterruptedException {

        // Open SauceDemo
        driver.get("https://www.saucedemo.com/");
        Thread.sleep(2000);

        // Login
        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();
        Thread.sleep(2000);

        // Add backpack to cart
        driver.findElement(
                By.id("add-to-cart-sauce-labs-backpack")
        ).click();
        Thread.sleep(2000);

        // Open shopping cart
        driver.findElement(By.className("shopping_cart_link")).click();
        Thread.sleep(2000);

        // Proceed to checkout
        driver.findElement(By.id("checkout")).click();
        Thread.sleep(2000);

        // Leave first name empty and enter remaining details
        driver.findElement(By.id("last-name")).sendKeys("Chauke");
        driver.findElement(By.id("postal-code")).sendKeys("1804");

        // Click continue
        driver.findElement(By.id("continue")).click();
        Thread.sleep(2000);

        // Verify validation message
        String errorMessage = driver.findElement(
                By.cssSelector("[data-test='error']")
        ).getText();

        Assert.assertTrue(
                errorMessage.contains("First Name is required"),
                "Expected first name validation message was not displayed."
        );

        System.out.println("PASS: First name is required.");
        System.out.println("Validation message: " + errorMessage);
    }
}
