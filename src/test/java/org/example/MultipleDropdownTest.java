
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class MultipleDropdownTest {

    @Test
    public void verifyMultipleDropdownSelection() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open a page with a standard multi-select dropdown
            driver.get("https://www.w3schools.com/tags/tryit.asp?filename=tryhtml_select_multiple");

            // Switch to the example iframe
            driver.switchTo().frame("iframeResult");

            // Find the dropdown
            WebElement dropdownElement =
                    driver.findElement(By.name("cars"));

            Select dropdown = new Select(dropdownElement);

            // Verify multiple selection is supported
            Assert.assertTrue(dropdown.isMultiple());

            // Select two options
            dropdown.selectByVisibleText("Volvo");
            dropdown.selectByVisibleText("Audi");

            // Verify two options are selected
            Assert.assertEquals(
                    dropdown.getAllSelectedOptions().size(), 2
            );

            System.out.println("PASS: Two options selected.");

            // Deselect Volvo
            dropdown.deselectByVisibleText("Volvo");

            Assert.assertEquals(
                    dropdown.getAllSelectedOptions().size(), 1
            );

            System.out.println("PASS: Volvo deselected successfully.");

        } finally {
            driver.quit();
        }
    }
}
