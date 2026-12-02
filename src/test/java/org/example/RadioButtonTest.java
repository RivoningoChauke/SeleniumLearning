
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RadioButtonTest {

    @Test
    public void verifyRadioButtonSelection() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://demoqa.com/radio-button");

            WebElement yesRadio =
                    driver.findElement(By.id("yesRadio"));

            WebElement impressiveRadio =
                    driver.findElement(By.id("impressiveRadio"));

            // Select Yes
            yesRadio.click();

            Assert.assertTrue(yesRadio.isSelected());

            System.out.println("PASS: Yes radio button selected.");

            // Select Impressive
            impressiveRadio.click();

            Assert.assertTrue(impressiveRadio.isSelected());

            Assert.assertFalse(yesRadio.isSelected());

            System.out.println("PASS: Impressive radio button selected.");
            System.out.println("PASS: Yes radio button is no longer selected.");

        } finally {
            driver.quit();
        }
    }
}
