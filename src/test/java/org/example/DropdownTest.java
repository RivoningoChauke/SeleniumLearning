
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;
import org.testng.annotations.Test;

public class DropdownTest {

    @Test
    public void verifyDropdownSelection() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open a page containing dropdown menus
            driver.get("https://the-internet.herokuapp.com/dropdown");

            // Find the dropdown element
            WebElement dropdownElement =
                    driver.findElement(By.id("dropdown"));

            // Create a Select object
            Select dropdown = new Select(dropdownElement);

            // Select an option by visible text
            dropdown.selectByVisibleText("Option 1");

            // Verify the selected option
            String selectedOption =
                    dropdown.getFirstSelectedOption().getText();

            Assert.assertEquals(selectedOption, "Option 1");

            System.out.println(
                    "PASS: Option 1 selected successfully."
            );

            // Select another option by value
            dropdown.selectByValue("2");

            selectedOption =
                    dropdown.getFirstSelectedOption().getText();

            Assert.assertEquals(selectedOption, "Option 2");

            System.out.println(
                    "PASS: Option 2 selected successfully."
            );

        } finally {
            driver.quit();
        }
    }
}
