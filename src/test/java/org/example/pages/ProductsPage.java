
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

    private final By removeBackpackButton =
            By.id("remove-sauce-labs-backpack");

    private final By shoppingCart =
            By.className("shopping_cart_link");

    private final By cartBadge =
            By.className("shopping_cart_badge");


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


    // Check if a product is displayed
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


    // Select a product by its name
    public void selectProduct(String productName) {

        List<WebElement> products =
                driver.findElements(productNames);

        for (WebElement product : products) {

            if (product.getText().equals(productName)) {
                product.click();
                return;
            }
        }

        throw new RuntimeException(
                "Product not found: " + productName
        );
    }


    // Add backpack to cart
    public void addBackpackToCart() {
        driver.findElement(addBackpackButton).click();
    }


    // Remove backpack from cart
    public void removeBackpackFromCart() {
        driver.findElement(removeBackpackButton).click();
    }


    // Open shopping cart
    public void openShoppingCart() {
        driver.findElement(shoppingCart).click();
    }


    // Get shopping cart badge count
    public String getCartBadgeCount() {
        return driver.findElement(cartBadge).getText();
    }

}
