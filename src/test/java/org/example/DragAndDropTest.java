
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DragAndDropTest {

    @Test
    public void verifyDragAndDrop() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open drag and drop practice page
            driver.get("https://the-internet.herokuapp.com/drag_and_drop");

            // Locate source and destination elements
            WebElement source = driver.findElement(By.id("column-a"));
            WebElement destination = driver.findElement(By.id("column-b"));

            // Create Actions object
            Actions actions = new Actions(driver);

            // Perform drag and drop
            actions.dragAndDrop(source, destination).perform();

            // Verify the elements have switched positions
            String firstColumn = driver.findElement(By.id("column-a")).getText();
            String secondColumn = driver.findElement(By.id("column-b")).getText();

            Assert.assertEquals(firstColumn, "B");
            Assert.assertEquals(secondColumn, "A");

            System.out.println("PASS: Element A moved to column B.");
            System.out.println("PASS: Element B moved to column A.");

        } finally {
            driver.quit();
        }
    }
}
