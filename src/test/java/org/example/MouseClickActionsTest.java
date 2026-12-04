
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class MouseClickActionsTest {

    @Test
    public void verifyMouseClickActions() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {
            // Maximise browser window
            driver.manage().window().maximize();

            // Create explicit wait
            WebDriverWait wait =
                    new WebDriverWait(driver, Duration.ofSeconds(10));

            // Create Actions object
            Actions actions = new Actions(driver);

            // Open DemoQA Buttons page
            driver.get("https://demoqa.com/buttons");

            // Locate the double-click button
            WebElement doubleClickButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("doubleClickBtn")
                    )
            );

            // Perform double-click
            actions.doubleClick(doubleClickButton).perform();

            Thread.sleep(1000);

            // Diagnostic information
            System.out.println("Current URL: " + driver.getCurrentUrl());
            System.out.println("Page title: " + driver.getTitle());
            System.out.println("Page content after double-click:");
            System.out.println(
                    driver.findElement(By.tagName("body")).getText()
            );

            // Verify double-click result
            WebElement doubleClickResult = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("doubleClickMessage")
                    )
            );

            Assert.assertEquals(
                    doubleClickResult.getText(),
                    "You have done a double click"
            );

            System.out.println(
                    "PASS: Double-click performed successfully."
            );

            // Locate right-click button
            WebElement rightClickButton = wait.until(
                    ExpectedConditions.elementToBeClickable(
                            By.id("rightClickBtn")
                    )
            );

            // Perform right-click
            actions.contextClick(rightClickButton).perform();

            // Verify right-click result
            WebElement rightClickResult = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.id("rightClickMessage")
                    )
            );

            Assert.assertEquals(
                    rightClickResult.getText(),
                    "You have done a right click"
            );

            System.out.println(
                    "PASS: Right-click performed successfully."
            );

        } finally {
            // Close browser
            driver.quit();
        }
    }
}
