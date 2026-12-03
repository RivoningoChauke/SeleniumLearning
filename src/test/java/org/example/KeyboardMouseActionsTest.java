
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class KeyboardMouseActionsTest {

    @Test
    public void verifyKeyboardAndMouseActions() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            Actions actions = new Actions(driver);

            // Open mouse hover practice page
            driver.get("https://the-internet.herokuapp.com/hovers");

            // Hover over the first profile
            WebElement profile = driver.findElement(
                    By.xpath("(//div[@class='figure'])[1]")
            );

            actions.moveToElement(profile).perform();

            // Verify that the profile caption appears
            WebElement caption = driver.findElement(
                    By.xpath("(//div[@class='figcaption'])[1]")
            );

            Assert.assertTrue(caption.isDisplayed());

            System.out.println("PASS: Mouse hover action successful.");

            // Open the key presses practice page
            driver.get("https://the-internet.herokuapp.com/key_presses");

            WebElement input = driver.findElement(By.id("target"));

            // Type using keyboard actions
            actions.click(input)
                    .sendKeys("Selenium Testing")
                    .perform();

            Assert.assertEquals(input.getAttribute("value"), "Selenium Testing");

            System.out.println("PASS: Keyboard input successful.");

        } finally {
            driver.quit();
        }
    }
}
