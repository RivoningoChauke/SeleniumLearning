
package org.example;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class BrowserHistoryTest {

    @Test
    public void verifyBrowserBackAndForward() {

        WebDriver driver = new ChromeDriver();

        try {
            driver.manage().window().maximize();

            // Open Google
            driver.get("https://www.google.com/");
            String firstPage = driver.getCurrentUrl();

            System.out.println("First page: " + firstPage);

            // Open Selenium website
            driver.get("https://www.selenium.dev/");
            String secondPage = driver.getCurrentUrl();

            System.out.println("Second page: " + secondPage);

            // Navigate back to Google
            driver.navigate().back();

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("google"),
                    "Browser did not return to Google!"
            );

            System.out.println("PASS: Browser returned to Google.");

            // Navigate forward to Selenium
            driver.navigate().forward();

            Assert.assertTrue(
                    driver.getCurrentUrl().contains("selenium.dev"),
                    "Browser did not return to Selenium!"
            );

            System.out.println("PASS: Browser returned to Selenium.");

        } finally {
            driver.quit();
        }
    }
}

