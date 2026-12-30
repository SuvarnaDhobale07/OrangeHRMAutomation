package com.orangehrm.driver;

import com.orangehrm.config.Config;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

/** Creates and closes the browser. ThreadLocal gives each parallel scenario its own browser. */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

    private DriverFactory() {
    }

    public static void start() {
        WebDriver driver = create(Config.get("browser").toLowerCase(), Config.getBoolean("headless"));
        DRIVER.set(driver);
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
    }

    public static WebDriver get() {
        WebDriver driver = DRIVER.get();
        if (driver == null) {
            throw new IllegalStateException("Browser has not been started for this scenario");
        }
        return driver;
    }

    public static boolean isStarted() {
        return DRIVER.get() != null;
    }

    public static void quit() {
        if (isStarted()) {
            try {
                DRIVER.get().quit();
            } finally {
                DRIVER.remove();
            }
        }
    }

    private static WebDriver create(String browser, boolean headless) {
        switch (browser) {
            case "chrome": {
                ChromeOptions options = new ChromeOptions();
                options.addArguments("--window-size=1440,900");
                if (headless) {
                    options.addArguments("--headless=new");
                }
                return new ChromeDriver(options);
            }
            case "edge": {
                EdgeOptions options = new EdgeOptions();
                options.addArguments("--window-size=1440,900");
                if (headless) {
                    options.addArguments("--headless=new");
                }
                return new EdgeDriver(options);
            }
            case "firefox": {
                FirefoxOptions options = new FirefoxOptions();
                options.addArguments("--width=1440", "--height=900");
                if (headless) {
                    options.addArguments("-headless");
                }
                return new FirefoxDriver(options);
            }
            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }
    }
}
