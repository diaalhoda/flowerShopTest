package com.flowershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class CartPopupPage extends BasePage {

    private final By cartPopup = By.id("cartPopup");
    private final By closeCartPopupButton = By.id("closeCartPopup");
    private final By cartItemsContainer = By.id("cartItems");
    private final By cartItemRemoveButton = By.cssSelector("#cartItems .remove"); // Specific remove button for an item
    private final By cartTotal = By.id("cartTotal");
    private final By clearCartButton = By.id("clearCart");
    private final By checkoutButton = By.id("checkout");

    public CartPopupPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public void openCartPopup() {
        // The cart popup is usually opened by clicking the cart button on the HomePage
        // This method assumes the cart button is already clicked or will be clicked externally.
        // For direct interaction, we ensure it's visible.
        isElementDisplayed(cartPopup);
        logger.info("Cart popup is open.");
    }

    public boolean isCartPopupDisplayed() {
        return isElementDisplayed(cartPopup);
    }

    public void closeCartPopup() {
        clickElement(closeCartPopupButton);
        isElementNotDisplayed(cartPopup); // Wait for popup to disappear
    }

    public String getCartItemsText() {
        return getElementText(cartItemsContainer);
    }

    public void removeItemFromCart(String productId) {
        // Find the specific remove button for the product by its data-pid attribute
        By specificRemoveButton = By.xpath(String.format("//button[@class='remove' and @data-pid='%s']", productId));
        clickElement(specificRemoveButton);
        logger.info("Removed item with product ID: " + productId + " from cart.");
    }

    public String getCartTotal() {
        return getElementText(cartTotal);
    }

    public void clearCart() {
        clickElement(clearCartButton);
        logger.info("Clicked clear cart button.");
    }

    public void clickCheckoutButton() {
        clickElement(checkoutButton);
        logger.info("Clicked checkout button.");
    }
}
