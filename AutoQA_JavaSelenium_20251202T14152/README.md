# Flower Shop Automation Project (Java Selenium TestNG)

This project provides automated tests for the Flower Shop web application using Java, Selenium WebDriver, and TestNG.

## Project Structure

- `pom.xml`: Maven project configuration with dependencies.
- `testng.xml`: TestNG suite configuration.
- `src/main/java/com/flowershop/pages`: Contains Page Object Model (POM) classes for different pages/components of the application.
- `src/test/java/com/flowershop/tests`: Contains TestNG test classes.

## Prerequisites

- Java Development Kit (JDK) 17 or higher.
- Maven (for dependency management and build).
- Google Chrome browser installed.

## Setup Instructions

1.  **Clone the repository (if applicable) or create the project structure.**
2.  **Navigate to the project root directory** (where `pom.xml` is located) in your terminal or command prompt.
3.  **Ensure Maven dependencies are downloaded**: Run `mvn clean install` to download all necessary libraries.

## Running Tests

Tests can be executed using Maven:

1.  **Run all tests via TestNG suite**: 
    ```bash
    mvn test
    ```
    This command will execute the tests defined in `testng.xml`.

2.  **Run a specific test class**: 
    ```bash
    mvn test -Dtest=FlowerShopTest
    ```

## Test Environment

-   **Browser**: Google Chrome
-   **Target Application**: The local HTML file located at `file:///C:/Users/User/Desktop/Flower%20Shop/index.html`.

## Key Features

-   **Page Object Model (POM)**: Enhances test maintainability and reusability.
-   **Explicit Waits**: Utilizes `WebDriverWait` for robust synchronization, eliminating flaky tests caused by timing issues.
-   **Logging**: Comprehensive logging using `java.util.logging.Logger` to track test execution and capture errors.
-   **Error Handling**: `try-catch` blocks for critical interactions to gracefully handle exceptions and provide detailed error messages.
-   **Browser Stability**: Configured ChromeOptions (`--remote-allow-origins=*`, `--start-maximized`, `--disable-dev-shm-usage`, `--no-sandbox`) for consistent execution across different environments (Windows/Linux/CI).
-   **Clean Teardown**: Ensures `driver.quit()` is called reliably to prevent zombie browser processes.
