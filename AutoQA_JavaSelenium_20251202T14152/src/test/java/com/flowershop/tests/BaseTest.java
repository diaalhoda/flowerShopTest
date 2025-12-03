package com.flowershop.tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Logger logger;
    private final String localFilePath = "file:///C:/Users/User/Desktop/Flower%20Shop/index.html";

    @BeforeMethod
    public void setUp() {
        logger = Logger.getLogger(getClass().getName());
        logger.log(Level.INFO, "Setting up WebDriver...");

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--remote-allow-origins=*");
        options.addArguments("--start-maximized");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--no-sandbox");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        logger.log(Level.INFO, "Navigating to local file: " + localFilePath);
        driver.get(localFilePath);
        logger.log(Level.INFO, "WebDriver setup complete.");
    }

    @AfterMethod
    public void tearDown() {
        logger.log(Level.INFO, "Tearing down WebDriver...");
        if (driver != null) {
            driver.quit();
            logger.log(Level.INFO, "WebDriver quit successfully.");
        }
    }
}
