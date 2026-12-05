
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GetCssValueTest {

    @Test
    public void verifyCssProperties() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Locate login button
            WebElement loginButton =
                    driver.findElement(By.id("login-button"));

            // Get background colour
            String backgroundColor =
                    loginButton.getCssValue("background-color");

            System.out.println("Background colour: " + backgroundColor);

            // Get font size
            String fontSize =
                    loginButton.getCssValue("font-size");

            System.out.println("Font size: " + fontSize);

            // Get font family
            String fontFamily =
                    loginButton.getCssValue("font-family");

            System.out.println("Font family: " + fontFamily);

            // Verify CSS properties are returned
            Assert.assertFalse(backgroundColor.isEmpty());
            Assert.assertFalse(fontSize.isEmpty());
            Assert.assertFalse(fontFamily.isEmpty());

            System.out.println("PASS: CSS properties retrieved successfully.");

        } finally {
            driver.quit();
        }
    }
}
