
package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutPage {

    private WebDriver driver;

    // Checkout information locators
    private final By firstNameField =
            By.id("first-name");

    private final By lastNameField =
            By.id("last-name");

    private final By postalCodeField =
            By.id("postal-code");

    private final By continueButton =
            By.id("continue");

    private final By finishButton =
            By.id("finish");

    private final By cancelButton =
            By.id("cancel");

    // Checkout confirmation locator
    private final By confirmationMessage =
            By.className("complete-header");

    // Constructor
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
    }

    // Enter customer information
    public void enterCustomerInformation(
            String firstName,
            String lastName,
            String postalCode) {

        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
    }

    // Continue to order overview
    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    // Complete the order
    public void clickFinish() {
        driver.findElement(finishButton).click();
    }

    // Cancel checkout
    public void clickCancel() {
        driver.findElement(cancelButton).click();
    }

    // Get order confirmation message
    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }
}
