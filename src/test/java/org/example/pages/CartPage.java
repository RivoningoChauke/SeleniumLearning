
package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {

    private WebDriver driver;

    // Shopping cart locators
    private final By cartItems =
            By.className("inventory_item_name");

    private final By checkoutButton =
            By.id("checkout");

    private final By continueShoppingButton =
            By.id("continue-shopping");

    // Constructor
    public CartPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get products displayed in cart
    public List<WebElement> getCartItems() {
        return driver.findElements(cartItems);
    }

    // Verify whether a product exists in cart
    public boolean isProductDisplayed(String productName) {

        for (WebElement item : getCartItems()) {

            if (item.getText().equals(productName)) {
                return true;
            }
        }

        return false;
    }

    // Click checkout
    public void clickCheckout() {
        driver.findElement(checkoutButton).click();
    }

    // Continue shopping
    public void continueShopping() {
        driver.findElement(continueShoppingButton).click();
    }
}
