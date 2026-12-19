
package org.example;

import org.example.pages.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;

public class ProductDetailsTest extends BaseTest {

    @Test
    public void inspectProductLinks() throws InterruptedException {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLoginButton();

        wait.until(ExpectedConditions.urlContains("inventory.html"));

        Thread.sleep(2000);

        // Display all product links
        List<WebElement> links = driver.findElements(
                By.cssSelector(".inventory_item a")
        );

        System.out.println("Number of product links: " + links.size());

        for (WebElement link : links) {
            System.out.println("Link text: " + link.getText());
            System.out.println("Link ID: " + link.getAttribute("id"));
            System.out.println("Link href: " + link.getAttribute("href"));
            System.out.println("-----------------------------");
        }

        // Display product names
        List<WebElement> products = driver.findElements(
                By.className("inventory_item_name")
        );

        System.out.println("Number of products: " + products.size());

        for (WebElement product : products) {
            System.out.println("Product: " + product.getText());
        }

        Thread.sleep(2000);
    }
}
