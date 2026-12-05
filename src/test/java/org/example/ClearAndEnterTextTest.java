
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ClearAndEnterTextTest {

    @Test
    public void verifyClearAndEnterText() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Locate username field
            WebElement username =
                    driver.findElement(By.id("user-name"));

            // Enter initial username
            username.sendKeys("wrong_user");

            System.out.println("Initial value: " +
                    username.getAttribute("value"));

            // Clear existing username
            username.clear();

            Assert.assertEquals(
                    username.getAttribute("value"), ""
            );

            System.out.println("PASS: Username field cleared.");

            // Enter correct username
            username.sendKeys("standard_user");

            // Verify new username
            String actualUsername =
                    username.getAttribute("value");

            System.out.println("New value: " + actualUsername);

            Assert.assertEquals(actualUsername, "standard_user");

            System.out.println("PASS: New username entered successfully.");

        } finally {
            driver.quit();
        }
    }
}
