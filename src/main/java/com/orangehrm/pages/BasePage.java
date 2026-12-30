package com.orangehrm.pages;

import com.orangehrm.config.Config;
import com.orangehrm.driver.DriverFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;

/** Common actions shared by every page. All waiting is explicit; there is no Thread.sleep. */
public abstract class BasePage {

    /** Grey overlay OrangeHRM puts over a form while it loads or saves. */
    private static final By FORM_LOADER = By.cssSelector(".oxd-form-loader");

    /** Spinner shown over tables and forms while data is loading. */
    private static final By SPINNER = By.cssSelector(".oxd-loading-spinner");
    private static final By NO_RECORDS = By.xpath("//span[normalize-space()='No Records Found']");
    private static final By RECORDS_COUNT = By.xpath("//span[contains(normalize-space(),'Found')]");

    protected final WebDriver driver = DriverFactory.get();
    private final WebDriverWait wait =
            new WebDriverWait(driver, Duration.ofSeconds(Config.getInt("timeout.seconds")));

    protected BasePage() {
        wait.pollingEvery(Duration.ofMillis(250)).ignoring(StaleElementReferenceException.class);
    }

    protected void open(String path) {
        driver.get(Config.get("base.url") + path);
    }

    protected WebElement visible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(FORM_LOADER));
        waitUntilStill(locator);
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    /** Waits until the element has the same position in two checks, so a click cannot miss it. */
    private void waitUntilStill(By locator) {
        AtomicReference<Rectangle> previous = new AtomicReference<>();
        wait.until(d -> {
            Rectangle current = d.findElement(locator).getRect();
            return current.equals(previous.getAndSet(current));
        });
    }

    /** Replaces the text. Select-all + delete is used because clear() is not noticed by Vue inputs. */
    protected void type(By locator, String text) {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(FORM_LOADER));
        WebElement field = visible(locator);
        field.sendKeys(Keys.chord(Keys.CONTROL, "a"), Keys.DELETE);
        field.sendKeys(text);
    }

    protected String textOf(By locator) {
        return visible(locator).getText().trim();
    }

    protected boolean isShown(By locator) {
        return becomesTrue(d -> d.findElement(locator).isDisplayed());
    }

    protected boolean urlContains(String part) {
        return becomesTrue(d -> d.getCurrentUrl().contains(part));
    }

    /** Polls until the condition is true; returns false (instead of throwing) if it never is. */
    protected boolean becomesTrue(Function<WebDriver, Boolean> condition) {
        try {
            return wait.until(condition);
        } catch (TimeoutException e) {
            return false;
        }
    }

    /** The spinner check matters: OrangeHRM can show "No Records Found" while it is still loading. */
    public boolean isNoRecordsShown() {
        return becomesTrue(d -> d.findElements(SPINNER).isEmpty() && d.findElement(NO_RECORDS).isDisplayed());
    }

    /** True once a table has finished loading, whether it found records or not. */
    protected boolean areResultsLoaded() {
        return becomesTrue(d -> d.findElements(SPINNER).isEmpty() && d.findElement(RECORDS_COUNT).isDisplayed());
    }

    /** OrangeHRM inputs mostly have no id or name, so they are found through their label. */
    protected static By inputByLabel(String label) {
        return By.xpath("//label[normalize-space()='" + label + "']"
                + "/ancestor::div[contains(concat(' ',normalize-space(@class),' '),' oxd-input-group ')]//input");
    }
}
