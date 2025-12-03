package com.flowershop.tests;

import com.flowershop.pages.CartPopupPage;
import com.flowershop.pages.HomePage;
import com.flowershop.pages.ProductModalPage;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.logging.Level;

public class FlowerShopTest extends BaseTest {

    @Test(priority = 1, description = "Verify page title and header elements")
    public void testPageLoadAndHeader() {
        logger.info("Starting testPageLoadAndHeader...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            String actualTitle = driver.getTitle();
            Assert.assertTrue(actualTitle.contains("Flower Shop"), "Page title does not contain 'Flower Shop'");
            logger.info("Page title verified: " + actualTitle);

            Assert.assertTrue(homePage.isBrandLogoDisplayed(), "Brand logo is not displayed");
            logger.info("Brand logo displayed.");

            Assert.assertTrue(homePage.isSearchInputDisplayed(), "Search input is not displayed");
            logger.info("Search input displayed.");

            Assert.assertTrue(homePage.isCartButtonDisplayed(), "Cart button is not displayed");
            logger.info("Cart button displayed.");

            Assert.assertEquals(homePage.getCartCount(), "0", "Initial cart count is not 0");
            logger.info("Initial cart count verified as 0.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testPageLoadAndHeader - " + e.getMessage(), e);
            Assert.fail("Test failed: testPageLoadAndHeader - " + e.getMessage());
        }
        logger.info("Finished testPageLoadAndHeader.");
    }

    @Test(priority = 2, description = "Search for a product and verify results")
    public void testSearchFunctionality() {
        logger.info("Starting testSearchFunctionality...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            homePage.enterSearchQuery("Rose");
            homePage.applyFilters(); // Implicitly applies search
            Assert.assertTrue(homePage.getResultsText().contains("product"), "Search results not displayed for 'Rose'");
            Assert.assertTrue(homePage.getProductTitles().stream().anyMatch(title -> title.contains("Rose")), "No 'Rose' product found in search results");
            logger.info("Search for 'Rose' successful.");

            homePage.clearSearch();
            homePage.applyFilters();
            Assert.assertTrue(homePage.getResultsText().contains("Showing 6 products"), "Clear search did not show all products");
            logger.info("Search cleared, all products displayed.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testSearchFunctionality - " + e.getMessage(), e);
            Assert.fail("Test failed: testSearchFunctionality - " + e.getMessage());
        }
        logger.info("Finished testSearchFunctionality.");
    }

    @Test(priority = 3, description = "Filter by category and verify")
    public void testFilterByCategory() {
        logger.info("Starting testFilterByCategory...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            homePage.selectCategory("Bouquet");
            homePage.applyFilters();
            Assert.assertTrue(homePage.getResultsText().contains("3 products"), "Category filter for 'Bouquet' failed");
            Assert.assertTrue(homePage.getProductTitles().stream().allMatch(title -> title.contains("Bouquet") || title.contains("Rose")), "Not all products in 'Bouquet' category");
            logger.info("Filter by 'Bouquet' category successful.");

            homePage.selectCategory("all");
            homePage.applyFilters();
            Assert.assertTrue(homePage.getResultsText().contains("6 products"), "Reset category filter failed");
            logger.info("Category filter reset successful.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testFilterByCategory - " + e.getMessage(), e);
            Assert.fail("Test failed: testFilterByCategory - " + e.getMessage());
        }
        logger.info("Finished testFilterByCategory.");
    }

    @Test(priority = 4, description = "Sort by price (low to high) and verify")
    public void testSortByPriceLowToHigh() {
        logger.info("Starting testSortByPriceLowToHigh...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            homePage.selectSortOption("price-asc");
            homePage.applyFilters();
            // Assuming products are rendered in order, check first and last or a few in between
            // This is a simplified check, a more robust one would get all prices and verify order
            Assert.assertTrue(homePage.getProductPrices().get(0) < homePage.getProductPrices().get(1), "Products not sorted by price low to high");
            logger.info("Sort by price low to high successful.");

            homePage.selectSortOption("featured"); // Reset sort
            homePage.applyFilters();
            logger.info("Sort option reset to featured.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testSortByPriceLowToHigh - " + e.getMessage(), e);
            Assert.fail("Test failed: testSortByPriceLowToHigh - " + e.getMessage());
        }
        logger.info("Finished testSortByPriceLowToHigh.");
    }

    @Test(priority = 5, description = "Adjust price range filter and verify")
    public void testPriceRangeFilter() {
        logger.info("Starting testPriceRangeFilter...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            homePage.setPriceRange(30);
            homePage.applyFilters();
            Assert.assertTrue(homePage.getResultsText().contains("3 products"), "Price range filter to 30 failed");
            Assert.assertTrue(homePage.getProductPrices().stream().allMatch(price -> price <= 30), "Not all products within price range <= 30");
            logger.info("Price range filter to 30 successful.");

            homePage.resetFilters();
            homePage.applyFilters();
            Assert.assertTrue(homePage.getResultsText().contains("6 products"), "Reset filters failed");
            logger.info("Filters reset successful.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testPriceRangeFilter - " + e.getMessage(), e);
            Assert.fail("Test failed: testPriceRangeFilter - " + e.getMessage());
        }
        logger.info("Finished testPriceRangeFilter.");
    }

    @Test(priority = 6, description = "Open product detail modal, verify details, and close it")
    public void testProductDetailModal() {
        logger.info("Starting testProductDetailModal...");
        HomePage homePage = new HomePage(driver, wait);
        ProductModalPage modalPage = new ProductModalPage(driver, wait);
        try {
            homePage.clickProductDetailsButton(0); // Click on the first product's details button
            Assert.assertTrue(modalPage.isModalDisplayed(), "Product modal is not displayed");
            logger.info("Product modal displayed.");

            Assert.assertTrue(modalPage.getModalTitle().contains("Rosy Rose Bouquet"), "Modal title mismatch");
            Assert.assertTrue(modalPage.getModalPrice().contains("25.00 JD"), "Modal price mismatch");
            logger.info("Modal details verified.");

            modalPage.closeModal();
            Assert.assertFalse(modalPage.isModalDisplayed(), "Product modal is still displayed after closing");
            logger.info("Product modal closed.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testProductDetailModal - " + e.getMessage(), e);
            Assert.fail("Test failed: testProductDetailModal - " + e.getMessage());
        }
        logger.info("Finished testProductDetailModal.");
    }

    @Test(priority = 7, description = "Add a product to cart from the main grid and verify cart count")
    public void testAddToCartFromGrid() {
        logger.info("Starting testAddToCartFromGrid...");
        HomePage homePage = new HomePage(driver, wait);
        CartPopupPage cartPage = new CartPopupPage(driver, wait);
        try {
            homePage.addProductToCartFromGrid(0); // Add first product
            Assert.assertEquals(homePage.getCartCount(), "1", "Cart count not updated after adding product");
            logger.info("Product added to cart from grid, cart count is 1.");

            cartPage.openCartPopup();
            Assert.assertTrue(cartPage.isCartPopupDisplayed(), "Cart popup is not displayed");
            Assert.assertTrue(cartPage.getCartItemsText().contains("Rosy Rose Bouquet"), "Cart item not found in popup");
            Assert.assertTrue(cartPage.getCartTotal().contains("25.00"), "Cart total mismatch");
            logger.info("Cart popup content verified.");

            cartPage.closeCartPopup();
            Assert.assertFalse(cartPage.isCartPopupDisplayed(), "Cart popup is still displayed after closing");
            logger.info("Cart popup closed.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testAddToCartFromGrid - " + e.getMessage(), e);
            Assert.fail("Test failed: testAddToCartFromGrid - " + e.getMessage());
        }
        logger.info("Finished testAddToCartFromGrid.");
    }

    @Test(priority = 8, description = "Add another product to cart from modal, increase quantity, and verify")
    public void testAddToCartFromModalAndQuantity() {
        logger.info("Starting testAddToCartFromModalAndQuantity...");
        HomePage homePage = new HomePage(driver, wait);
        ProductModalPage modalPage = new ProductModalPage(driver, wait);
        CartPopupPage cartPage = new CartPopupPage(driver, wait);
        try {
            homePage.clickProductDetailsButton(1); // Open second product
            modalPage.increaseQuantity(2); // Increase to 3 (initial 1 + 2)
            Assert.assertEquals(modalPage.getQuantity(), "3", "Quantity not increased in modal");
            logger.info("Quantity increased to 3 in modal.");

            modalPage.addToCartFromModal();
            Assert.assertFalse(modalPage.isModalDisplayed(), "Modal not closed after adding to cart");
            Assert.assertEquals(homePage.getCartCount(), "4", "Cart count not updated after adding from modal"); // 1 (from previous test) + 3 = 4
            logger.info("Product added from modal, cart count is 4.");

            cartPage.openCartPopup();
            Assert.assertTrue(cartPage.getCartItemsText().contains("Surprise Flower Box"), "Second product not in cart");
            Assert.assertTrue(cartPage.getCartTotal().contains("160.00"), "Cart total mismatch after adding second product"); // 25 + (3 * 45) = 25 + 135 = 160
            logger.info("Cart popup content verified after adding second product.");

            cartPage.closeCartPopup();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testAddToCartFromModalAndQuantity - " + e.getMessage(), e);
            Assert.fail("Test failed: testAddToCartFromModalAndQuantity - " + e.getMessage());
        }
        logger.info("Finished testAddToCartFromModalAndQuantity.");
    }

    @Test(priority = 9, description = "Remove an item from the cart popup")
    public void testRemoveItemFromCart() {
        logger.info("Starting testRemoveItemFromCart...");
        HomePage homePage = new HomePage(driver, wait);
        CartPopupPage cartPage = new CartPopupPage(driver, wait);
        try {
            cartPage.openCartPopup();
            cartPage.removeItemFromCart("p1"); // Remove Rosy Rose Bouquet
            Assert.assertFalse(cartPage.getCartItemsText().contains("Rosy Rose Bouquet"), "Rosy Rose Bouquet still in cart");
            Assert.assertEquals(homePage.getCartCount(), "3", "Cart count not updated after removing item");
            Assert.assertTrue(cartPage.getCartTotal().contains("135.00"), "Cart total mismatch after removing item"); // 160 - 25 = 135
            logger.info("Item removed from cart, cart count is 3.");

            cartPage.closeCartPopup();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testRemoveItemFromCart - " + e.getMessage(), e);
            Assert.fail("Test failed: testRemoveItemFromCart - " + e.getMessage());
        }
        logger.info("Finished testRemoveItemFromCart.");
    }

    @Test(priority = 10, description = "Clear the entire cart")
    public void testClearCart() {
        logger.info("Starting testClearCart...");
        HomePage homePage = new HomePage(driver, wait);
        CartPopupPage cartPage = new CartPopupPage(driver, wait);
        try {
            cartPage.openCartPopup();
            cartPage.clearCart();
            Assert.assertEquals(homePage.getCartCount(), "0", "Cart count not 0 after clearing cart");
            Assert.assertTrue(cartPage.getCartItemsText().contains("Cart is empty"), "Cart not empty after clearing");
            Assert.assertTrue(cartPage.getCartTotal().contains("0.00"), "Cart total not 0.00 after clearing");
            logger.info("Cart cleared successfully.");

            cartPage.closeCartPopup();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testClearCart - " + e.getMessage(), e);
            Assert.fail("Test failed: testClearCart - " + e.getMessage());
        }
        logger.info("Finished testClearCart.");
    }

    @Test(priority = 11, description = "Attempt checkout with empty cart")
    public void testCheckoutEmptyCart() {
        logger.info("Starting testCheckoutEmptyCart...");
        CartPopupPage cartPage = new CartPopupPage(driver, wait);
        try {
            cartPage.openCartPopup();
            cartPage.clickCheckoutButton();
            // Verify alert message for empty cart
            String alertText = driver.switchTo().alert().getText();
            Assert.assertTrue(alertText.contains("Cart is empty!"), "Alert for empty cart not displayed or incorrect");
            driver.switchTo().alert().accept();
            logger.info("Empty cart checkout alert handled.");

            cartPage.closeCartPopup();
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testCheckoutEmptyCart - " + e.getMessage(), e);
            Assert.fail("Test failed: testCheckoutEmptyCart - " + e.getMessage());
        }
        logger.info("Finished testCheckoutEmptyCart.");
    }

    @Test(priority = 12, description = "Attempt checkout with items in cart")
    public void testCheckoutWithItems() {
        logger.info("Starting testCheckoutWithItems...");
        HomePage homePage = new HomePage(driver, wait);
        CartPopupPage cartPage = new CartPopupPage(driver, wait);
        try {
            homePage.addProductToCartFromGrid(0); // Add one product
            cartPage.openCartPopup();
            cartPage.clickCheckoutButton();
            // Verify alert message for successful checkout simulation
            String alertText = driver.switchTo().alert().getText();
            Assert.assertTrue(alertText.contains("Thank you!"), "Alert for checkout not displayed or incorrect");
            driver.switchTo().alert().accept();
            logger.info("Checkout with items alert handled.");

            // Verify cart is cleared after checkout
            Assert.assertEquals(homePage.getCartCount(), "0", "Cart not cleared after checkout");
            Assert.assertFalse(cartPage.isCartPopupDisplayed(), "Cart popup still displayed after checkout");
            logger.info("Cart cleared after checkout.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testCheckoutWithItems - " + e.getMessage(), e);
            Assert.fail("Test failed: testCheckoutWithItems - " + e.getMessage());
        }
        logger.info("Finished testCheckoutWithItems.");
    }

    @Test(priority = 13, description = "Interact with 'WhatsApp' and 'Call' buttons (alert handling)")
    public void testContactButtons() {
        logger.info("Starting testContactButtons...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            homePage.clickWhatsAppButton();
            String alertText = driver.switchTo().alert().getText();
            Assert.assertTrue(alertText.contains("WhatsApp"), "WhatsApp alert not displayed or incorrect");
            driver.switchTo().alert().accept();
            logger.info("WhatsApp button alert handled.");

            homePage.clickCallButton();
            alertText = driver.switchTo().alert().getText();
            Assert.assertTrue(alertText.contains("Call"), "Call alert not displayed or incorrect");
            driver.switchTo().alert().accept();
            logger.info("Call button alert handled.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testContactButtons - " + e.getMessage(), e);
            Assert.fail("Test failed: testContactButtons - " + e.getMessage());
        }
        logger.info("Finished testContactButtons.");
    }

    @Test(priority = 14, description = "Test 'Scroll to top' button visibility and click")
    public void testScrollToTopButton() {
        logger.info("Starting testScrollToTopButton...");
        HomePage homePage = new HomePage(driver, wait);
        try {
            // Scroll down to make button visible
            homePage.scrollToEndOfPage();
            Assert.assertTrue(homePage.isScrollToTopButtonDisplayed(), "Scroll to top button is not displayed after scrolling down");
            logger.info("Scroll to top button displayed after scrolling down.");

            homePage.clickScrollToTopButton();
            // Verify scroll position (simple check: title is visible)
            Assert.assertTrue(homePage.isBrandLogoDisplayed(), "Page did not scroll to top after clicking button");
            logger.info("Scrolled to top successfully.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Test failed: testScrollToTopButton - " + e.getMessage(), e);
            Assert.fail("Test failed: testScrollToTopButton - " + e.getMessage());
        }
        logger.info("Finished testScrollToTopButton.");
    }
}