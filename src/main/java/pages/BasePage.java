package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public class BasePage {

    WebDriver driver;
    WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void open(String url) {
        driver.get(url);
        waitForPageToLoad();
    }

    // Wait until the page is fully loaded (document.readyState = complete).
    // This prevents Selenium from interacting with elements before they are rendered.
    // It is especially useful for Next.js applications that load content dynamically.
    private void waitForPageToLoad() {
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    public WebElement find(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    // Use presenceOfElementLocated for elements that exist in the DOM
    // but are not visible, such as hidden file upload inputs.
    public WebElement findPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public List<WebElement> findAll(By locator) {
        return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
    }

    public void click(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    // Useful when a locator matches multiple elements on the page (e.g. an
    // icon class reused elsewhere, some hidden), and elementToBeClickable
    // keeps timing out because it grabbed the wrong (hidden) one.
    // We loop through all matches, find the first one that's actually visible,
    // and click it with JavaScript to bypass normal visibility/interactability checks.
    public void clickVisible(By locator) {
        List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
        for (WebElement element : elements) {
            if (element.isDisplayed()) {
                // Use dispatchEvent instead of element.click() because SVG
                // elements don't have a native .click() method like HTML
                // elements do - dispatchEvent works for both.
                ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].dispatchEvent(new MouseEvent('click', " +
                                "{bubbles: true, cancelable: true, view: window}));",
                        element);
                return;
            }
        }
        throw new NoSuchElementException("No visible element found for locator: " + locator);
    }

    public void typeText(By locator, String text) {
        WebElement element = find(locator);
        element.clear();
        element.sendKeys(text);
    }

    public String getText(By locator) {
        return find(locator).getText();
    }

    public boolean isDisplayed(By locator) {
        try {
            return find(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    // Check whether the field passes the browser's built-in HTML5 validation.
    // This is useful for inputs such as type="email", where validation is handled
    // by the browser instead of displaying a DOM validation message.
    public boolean isFieldValid(By locator) {
        WebElement element = find(locator);
        return (Boolean) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].checkValidity();", element);
    }

    // Wait until the current URL contains the expected fragment.
    // This is useful for Next.js applications where client-side routing
    // may take a short time to update the URL.
    public void waitForUrlContains(String fragment) {
        wait.until(ExpectedConditions.urlContains(fragment));
    }
}