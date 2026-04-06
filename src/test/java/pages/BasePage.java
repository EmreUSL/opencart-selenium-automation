package pages;

import config.ConfigManager;
import driver.DriverManager;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {
    protected final WebDriverWait wait;
    protected final FluentWait<WebDriver> fluentWait;

    protected BasePage() {
        WebDriver driver = DriverManager.getDriver();

        int timeout      = ConfigManager.getExplicitWaitSeconds();
        int pollInterval = ConfigManager.getPollIntervalSeconds();

        this.wait = new WebDriverWait(driver, Duration.ofSeconds(timeout));

        this.fluentWait = new FluentWait<>(driver)
                .withTimeout(Duration.ofSeconds(timeout))
                .pollingEvery(Duration.ofMillis(pollInterval))
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class);

    }

    protected void click(By locator) {
        try {
           WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
           element.click();
        } catch (TimeoutException e) {
           throw new NoSuchElementException("Element not found");
        }
    }
}
