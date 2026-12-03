
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ConfirmationAlertTest {

    @Test
    public void verifyConfirmationAlert() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://the-internet.herokuapp.com/javascript_alerts");

            // Click the confirmation alert button
            driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

            // Switch to the alert
            Alert alert = driver.switchTo().alert();

            // Verify the alert message
            Assert.assertEquals(alert.getText(), "I am a JS Confirm");

            // Accept the alert
            alert.accept();

            // Verify the result after accepting
            String result = driver.findElement(By.id("result")).getText();

            Assert.assertEquals(result, "You clicked: Ok");

            System.out.println("PASS: Confirmation alert accepted.");

            // Open the confirmation alert again
            driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

            // Dismiss the alert
            driver.switchTo().alert().dismiss();

            // Verify the result after dismissing
            result = driver.findElement(By.id("result")).getText();

            Assert.assertEquals(result, "You clicked: Cancel");

            System.out.println("PASS: Confirmation alert dismissed.");

        } finally {
            driver.quit();
        }
    }
}
