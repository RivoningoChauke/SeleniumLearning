
package org.example.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class ProductsPage {

    private WebDriver driver;

    // Products page locators
    private final By productsTitle =
            By.className("title");

    private final By productNames =
            By.className("inventory_item_name");

    private final By addBackpackButton =
            By.id("add-to-cart-sauce-labs-backpack");

    private final By shoppingCart =
            By.className("shopping_cart_link");

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Get products page title
    public String getProductsTitle() {
        return driver.findElement(productsTitle).getText();
    }

    // Get number of products displayed
    public int getProductCount() {
        List<WebElement> products =
                driver.findElements(productNames);

        return products.size();
    }

    // Get product names
    public List<WebElement> getProducts() {
        return driver.findElements(productNames);
    }

    // Add backpack to cart
    public void addBackpackToCart() {
        driver.findElement(addBackpackButton).click();
    }

    // Open shopping cart
    public void openShoppingCart() {
        driver.findElement(shoppingCart).click();
    }

    // Select a product by its name
    public void selectProduct(String productName) {

        List<WebElement> products =
                driver.findElements(productNames);

        for (WebElement product : products) {

            if (product.getText().equals(productName)) {
                product.click();
                break;
            }
        }
    }

    // Check whether a product exists
    public boolean isProductDisplayed(String productName) {

        List<WebElement> products =
                driver.findElements(productNames);

        for (WebElement product : products) {

            if (product.getText().equals(productName)) {
                return true;
            }
        }

        return false;
    }
}
