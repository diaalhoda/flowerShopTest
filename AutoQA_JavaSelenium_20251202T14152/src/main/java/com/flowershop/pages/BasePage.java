package com.flowershop.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BasePage {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Logger logger;

    public BasePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        this.logger = Logger.getLogger(getClass().getName());
    }

    protected WebElement findElement(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            logger.log(Level.INFO, "Found element: " + locator.toString());
            return element;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to find element: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Element not found: " + locator.toString(), e);
        }
    }

    protected List<WebElement> findElements(By locator) {
        try {
            List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
            logger.log(Level.INFO, "Found " + elements.size() + " elements for: " + locator.toString());
            return elements;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to find elements: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Elements not found: " + locator.toString(), e);
        }
    }

    protected void clickElement(By locator) {
        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
            logger.log(Level.INFO, "Clicked element: " + locator.toString());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to click element: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Failed to click element: " + locator.toString(), e);
        }
    }

    protected void sendKeysToElement(By locator, String text) {
        try {
            WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            element.clear();
            element.sendKeys(text);
            logger.log(Level.INFO, "Sent keys '" + text + "' to element: " + locator.toString());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to send keys to element: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Failed to send keys to element: " + locator.toString(), e);
        }
    }

    protected String getElementText(By locator) {
        try {
            String text = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).getText();
            logger.log(Level.INFO, "Got text '" + text + "' from element: " + locator.toString());
            return text;
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to get text from element: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Failed to get text from element: " + locator.toString(), e);
        }
    }

    protected boolean isElementDisplayed(By locator) {
        try {
            boolean displayed = wait.until(ExpectedConditions.visibilityOfElementLocated(locator)).isDisplayed();
            logger.log(Level.INFO, "Element " + locator.toString() + " is displayed: " + displayed);
            return displayed;
        } catch (Exception e) {
            logger.log(Level.INFO, "Element " + locator.toString() + " is not displayed (or not found): " + e.getMessage());
            return false;
        }
    }

    protected boolean isElementNotDisplayed(By locator) {
        try {
            boolean notDisplayed = wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
            logger.log(Level.INFO, "Element " + locator.toString() + " is not displayed: " + notDisplayed);
            return notDisplayed;
        } catch (Exception e) {
            logger.log(Level.INFO, "Element " + locator.toString() + " is still displayed (or error): " + e.getMessage());
            return false;
        }
    }

    protected void selectByVisibleText(By locator, String text) {
        try {
            WebElement selectElement = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
            Select select = new Select(selectElement);
            select.selectByVisibleText(text);
            logger.log(Level.INFO, "Selected '" + text + "' from dropdown: " + locator.toString());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to select '" + text + "' from dropdown: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Failed to select from dropdown: " + locator.toString(), e);
        }
    }

    protected void setRangeInputValue(By locator, int value) {
        try {
            WebElement rangeInput = findElement(locator);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].value = arguments[1]; arguments[0].dispatchEvent(new Event('input'));", rangeInput, value);
            logger.log(Level.INFO, "Set range input " + locator.toString() + " to value: " + value);
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to set range input value for: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Failed to set range input value: " + locator.toString(), e);
        }
    }

    protected void scrollToElement(By locator) {
        try {
            WebElement element = findElement(locator);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            logger.log(Level.INFO, "Scrolled to element: " + locator.toString());
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to scroll to element: " + locator.toString() + " - " + e.getMessage(), e);
            throw new RuntimeException("Failed to scroll to element: " + locator.toString(), e);
        }
    }

    public void scrollToEndOfPage() {
        try {
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
            logger.log(Level.INFO, "Scrolled to the end of the page.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to scroll to end of page: " + e.getMessage(), e);
            throw new RuntimeException("Failed to scroll to end of page", e);
        }
    }

    protected void waitForAlertAndAccept() {
        try {
            wait.until(ExpectedConditions.alertIsPresent());
            driver.switchTo().alert().accept();
            logger.log(Level.INFO, "Accepted alert.");
        } catch (Exception e) {
            logger.log(Level.SEVERE, "Failed to wait for and accept alert: " + e.getMessage(), e);
            throw new RuntimeException("Failed to handle alert", e);
        }
    }
}
