
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.Alert;
import org.testng.Assert;
import org.testng.annotations.Test;

public class JavaScriptAlertsTest {

    @Test
    public void verifyJavaScriptAlerts() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            driver.get("https://the-internet.herokuapp.com/javascript_alerts");

            // Click the first button to open a JavaScript alert
            driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

            // Switch to the alert
            Alert alert = driver.switchTo().alert();

            // Verify the alert message
            Assert.assertEquals(alert.getText(), "I am a JS Alert");

            // Accept the alert
            alert.accept();

            System.out.println("PASS: JavaScript alert accepted successfully.");

        } finally {
            driver.quit();
        }
    }
}
