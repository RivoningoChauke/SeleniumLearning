
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WebElementInformationTest {

    @Test
    public void verifyWebElementInformation() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open SauceDemo
            driver.get("https://www.saucedemo.com/");

            // Locate login button
            WebElement loginButton =
                    driver.findElement(By.id("login-button"));

            // Get button text
            String buttonText = loginButton.getText();
            System.out.println("Button text: " + buttonText);

            // Get button value
            String buttonValue = loginButton.getAttribute("value");
            System.out.println("Button value: " + buttonValue);

            // Verify button value
            Assert.assertEquals(buttonValue, "Login");
            System.out.println("PASS: Button value is correct.");

            // Get button type
            String buttonType = loginButton.getAttribute("type");
            System.out.println("Button type: " + buttonType);

            // Verify button type
            Assert.assertEquals(buttonType, "submit");
            System.out.println("PASS: Button type is correct.");

            // Get tag name
            String tagName = loginButton.getTagName();
            System.out.println("Tag name: " + tagName);

            // Verify tag name
            Assert.assertEquals(tagName, "input");
            System.out.println("PASS: Tag name is correct.");

        } finally {
            driver.quit();
        }
    }
}
