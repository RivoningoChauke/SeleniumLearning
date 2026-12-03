
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FramesTest {

    @Test
    public void verifyFrameInteraction() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open the Frames practice page
            driver.get("https://the-internet.herokuapp.com/frames");

            // Open the Nested Frames section
            driver.findElement(By.linkText("iFrame")).click();

            // Switch into the editor frame
            driver.switchTo().frame("mce_0_ifr");

            // Locate the text inside the editor
            String frameText = driver.findElement(By.id("tinymce")).getText();

            // Verify the frame text
            Assert.assertTrue(frameText.contains("Your content goes here"));

            System.out.println("PASS: Successfully accessed text inside the iFrame.");

            // Return to the main page
            driver.switchTo().defaultContent();

            // Verify the main page heading
            String heading = driver.findElement(By.tagName("h3")).getText();

            Assert.assertEquals(heading, "An iFrame containing the TinyMCE WYSIWYG Editor");

            System.out.println("PASS: Successfully returned to the main page.");

        } finally {
            driver.quit();
        }
    }
}
