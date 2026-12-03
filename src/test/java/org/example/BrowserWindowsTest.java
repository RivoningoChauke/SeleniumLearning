
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.ArrayList;

public class BrowserWindowsTest {

    @Test
    public void verifyBrowserWindows() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open the practice website
            driver.get("https://the-internet.herokuapp.com/windows");

            // Store the original window handle
            String originalWindow = driver.getWindowHandle();

            // Click the link to open a new window
            driver.findElement(By.linkText("Click Here")).click();

            // Get all open window handles
            ArrayList<String> windows =
                    new ArrayList<>(driver.getWindowHandles());

            // Switch to the new window
            driver.switchTo().window(windows.get(1));

            // Verify the new window title
            Assert.assertEquals(driver.getTitle(), "New Window");

            System.out.println("PASS: Successfully switched to the new window.");

            // Close the new window
            driver.close();

            // Return to the original window
            driver.switchTo().window(originalWindow);

            // Verify the original page
            Assert.assertTrue(
                    driver.getTitle().contains("The Internet")
            );

            System.out.println("PASS: Successfully returned to the original window.");

        } finally {
            driver.quit();
        }
    }
}
