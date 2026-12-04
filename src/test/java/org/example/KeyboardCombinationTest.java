
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardCombinationTest {

    @Test
    public void verifyKeyboardCombinations() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open keyboard practice page
            driver.get("https://the-internet.herokuapp.com/key_presses");

            // Locate the input field
            WebElement input = driver.findElement(By.id("target"));

            // Enter text
            input.sendKeys("selenium testing");

            // Select all text using CTRL + A
            Actions actions = new Actions(driver);

            actions.keyDown(Keys.CONTROL)
                    .sendKeys("a")
                    .keyUp(Keys.CONTROL)
                    .perform();

            // Replace selected text
            actions.sendKeys("Automation Testing")
                    .perform();

            // Verify the new text
            Assert.assertEquals(
                    input.getAttribute("value"),
                    "Automation Testing"
            );

            System.out.println("PASS: CTRL + A selected all text.");
            System.out.println("PASS: Selected text was replaced.");

            // Clear the input
            input.clear();

            // Verify input is empty
            Assert.assertEquals(input.getAttribute("value"), "");

            System.out.println("PASS: Input field cleared successfully.");

        } finally {
            driver.quit();
        }
    }
}
