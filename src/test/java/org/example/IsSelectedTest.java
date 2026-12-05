
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class IsSelectedTest {

    @Test
    public void verifySelectedState() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open a checkbox demonstration page
            driver.get("https://the-internet.herokuapp.com/checkboxes");

            // Locate both checkboxes
            WebElement firstCheckbox =
                    driver.findElement(By.xpath("//input[@type='checkbox'][1]"));

            WebElement secondCheckbox =
                    driver.findElement(By.xpath("//input[@type='checkbox'][2]"));

            // Check initial selection states
            System.out.println("First checkbox selected: "
                    + firstCheckbox.isSelected());

            System.out.println("Second checkbox selected: "
                    + secondCheckbox.isSelected());

            // Select first checkbox if not already selected
            if (!firstCheckbox.isSelected()) {
                firstCheckbox.click();
            }

            // Deselect second checkbox if selected
            if (secondCheckbox.isSelected()) {
                secondCheckbox.click();
            }

            // Verify final states
            Assert.assertTrue(firstCheckbox.isSelected());
            Assert.assertFalse(secondCheckbox.isSelected());

            System.out.println("PASS: First checkbox is selected.");
            System.out.println("PASS: Second checkbox is deselected.");

        } finally {
            driver.quit();
        }
    }
}
