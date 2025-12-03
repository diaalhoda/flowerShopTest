package com.flowershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;
import java.util.stream.Collectors;

public class HomePage extends BasePage {

    // Header Elements
    private final By brandLogo = By.cssSelector(".brand .logo");
    private final By searchInput = By.id("searchInput");
    private final By clearSearchButton = By.id("clearSearch");
    private final By cartButton = By.id("cartBtn");
    private final By cartCount = By.id("cartCount");

    // Filter Elements
    private final By categorySelect = By.id("categorySelect");
    private final By sortSelect = By.id("sortSelect");
    private final By priceRangeInput = By.id("priceRange");
    private final By clearFiltersButton = By.id("clearFilters");
    private final By applyFiltersButton = By.id("applyFilters");

    // Product Grid Elements
    private final By productsGrid = By.id("productsGrid");
    private final By productCards = By.cssSelector("#productsGrid .product");
    private final By productTitle = By.cssSelector(".p-title");
    private final By productPrice = By.cssSelector(".price");
    private final By productDetailsButton = By.xpath(".//button[text()='Details']"); // Relative to product card
    private final By addToCartButton = By.xpath(".//button[text()='Add']"); // Relative to product card
    private final By resultsText = By.id("resultsText");

    // Footer/Sidebar Buttons
    private final By whatsAppButton = By.xpath("//button[text()='WhatsApp']");
    private final By callButton = By.xpath("//button[text()='Call']");
    private final By scrollToTopButton = By.id("toTop");

    public HomePage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    // Header Actions
    public boolean isBrandLogoDisplayed() {
        return isElementDisplayed(brandLogo);
    }

    public boolean isSearchInputDisplayed() {
        return isElementDisplayed(searchInput);
    }

    public void enterSearchQuery(String query) {
        sendKeysToElement(searchInput, query);
    }

    public void clearSearch() {
        clickElement(clearSearchButton);
    }

    public boolean isCartButtonDisplayed() {
        return isElementDisplayed(cartButton);
    }

    public String getCartCount() {
        return getElementText(cartCount);
    }

    // Filter Actions
    public void selectCategory(String category) {
        selectByVisibleText(categorySelect, category);
    }

    public void selectSortOption(String option) {
        selectByVisibleText(sortSelect, option);
    }

    public void setPriceRange(int value) {
        setRangeInputValue(priceRangeInput, value);
    }

    public void applyFilters() {
        clickElement(applyFiltersButton);
    }

    public void resetFilters() {
        clickElement(clearFiltersButton);
    }

    // Product Grid Actions
    public String getResultsText() {
        return getElementText(resultsText);
    }

    public List<String> getProductTitles() {
        return findElements(productCards).stream()
                .map(card -> card.findElement(productTitle).getText())
                .collect(Collectors.toList());
    }

    public List<Double> getProductPrices() {
        return findElements(productCards).stream()
                .map(card -> Double.parseDouble(card.findElement(productPrice).getText().replace(" JD", "")))
                .collect(Collectors.toList());
    }

    public void clickProductDetailsButton(int index) {
        findElements(productCards).get(index).findElement(productDetailsButton).click();
        logger.info("Clicked details button for product at index: " + index);
    }

    public void addProductToCartFromGrid(int index) {
        findElements(productCards).get(index).findElement(addToCartButton).click();
        logger.info("Clicked add to cart button for product at index: " + index);
    }

    // Sidebar/Footer Actions
    public void clickWhatsAppButton() {
        clickElement(whatsAppButton);
        logger.info("Clicked WhatsApp button.");
    }

    public void clickCallButton() {
        clickElement(callButton);
        logger.info("Clicked Call button.");
    }

    public boolean isScrollToTopButtonDisplayed() {
        return isElementDisplayed(scrollToTopButton);
    }

    public void clickScrollToTopButton() {
        clickElement(scrollToTopButton);
        logger.info("Clicked Scroll to Top button.");
    }
}
