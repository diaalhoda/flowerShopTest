package com.flowershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductModalPage extends BasePage {

    private final By modalBackdrop = By.id("modalBackdrop");
    private final By closeModalButton = By.id("closeModalBtn");
    private final By modalImage = By.id("modalImage");
    private final By modalTitle = By.id("modalTitle");
    private final By modalDesc = By.id("modalDesc");
    private final By modalPrice = By.id("modalPrice");
    private final By modalStock = By.id("modalStock");
    private final By qtyInput = By.id("qtyInput");
    private final By incQtyButton = By.id("incQty");
    private final By decQtyButton = By.id("decQty");
    private final By addToCartModalButton = By.id("addToCartModal");
    private final By buyNowButton = By.id("buyNow");

    public ProductModalPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    public boolean isModalDisplayed() {
        return isElementDisplayed(modalBackdrop);
    }

    public void closeModal() {
        clickElement(closeModalButton);
        isElementNotDisplayed(modalBackdrop); // Wait for modal to disappear
    }

    public String getModalTitle() {
        return getElementText(modalTitle);
    }

    public String getModalDescription() {
        return getElementText(modalDesc);
    }

    public String getModalPrice() {
        return getElementText(modalPrice);
    }

    public String getModalStock() {
        return getElementText(modalStock);
    }

    public String getQuantity() {
        return findElement(qtyInput).getAttribute("value");
    }

    public void setQuantity(int quantity) {
        sendKeysToElement(qtyInput, String.valueOf(quantity));
    }

    public void increaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            clickElement(incQtyButton);
        }
        logger.info("Increased quantity by " + times + ". Current quantity: " + getQuantity());
    }

    public void decreaseQuantity(int times) {
        for (int i = 0; i < times; i++) {
            clickElement(decQtyButton);
        }
        logger.info("Decreased quantity by " + times + ". Current quantity: " + getQuantity());
    }

    public void addToCartFromModal() {
        clickElement(addToCartModalButton);
        isElementNotDisplayed(modalBackdrop); // Wait for modal to disappear
    }

    public void clickBuyNow() {
        clickElement(buyNowButton);
    }
}
