
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

public class CheckboxTest {

    @Test
    public void verifyCheckboxSelection() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open checkbox practice webpage
            driver.get("https://the-internet.herokuapp.com/checkboxes");

            // Find all checkboxes
            List<WebElement> checkboxes =
                    driver.findElements(By.cssSelector("input[type='checkbox']"));

            // Verify that two checkboxes are available
            Assert.assertEquals(checkboxes.size(), 2);

            // Select the first checkbox if it is not selected
            if (!checkboxes.get(0).isSelected()) {
                checkboxes.get(0).click();
            }

            // Deselect the second checkbox if it is selected
            if (checkboxes.get(1).isSelected()) {
                checkboxes.get(1).click();
            }

            // Verify checkbox states
            Assert.assertTrue(checkboxes.get(0).isSelected());
            Assert.assertFalse(checkboxes.get(1).isSelected());

            System.out.println("PASS: First checkbox is selected.");
            System.out.println("PASS: Second checkbox is deselected.");

        } finally {
            driver.quit();
        }
    }
}
