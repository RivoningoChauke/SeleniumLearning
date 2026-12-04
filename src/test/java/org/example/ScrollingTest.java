
package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ScrollingTest {

    @Test
    public void verifyScrollingAndVisibility() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open a long webpage
            driver.get("https://the-internet.herokuapp.com/large");

            // Locate an element near the bottom
            WebElement bottomElement =
                    driver.findElement(By.id("sibling-50.3"));

            // Create JavaScript Executor
            JavascriptExecutor js =
                    (JavascriptExecutor) driver;

            // Scroll to the element
            js.executeScript(
                    "arguments[0].scrollIntoView({block: 'center'});",
                    bottomElement
            );

            // Verify element is displayed
            Assert.assertTrue(bottomElement.isDisplayed());

            System.out.println(
                    "PASS: Successfully scrolled to the element."
            );

            // Check whether the element is within the viewport
            Boolean isInViewport = (Boolean) js.executeScript(
                    "var rect = arguments[0].getBoundingClientRect();" +
                            "return rect.top < window.innerHeight && rect.bottom > 0;",
                    bottomElement
            );

            Assert.assertTrue(isInViewport);

            System.out.println(
                    "PASS: Element is visible in the browser viewport."
            );

        } finally {
            driver.quit();
        }
    }
}
