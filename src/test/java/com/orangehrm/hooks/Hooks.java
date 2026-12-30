package com.orangehrm.hooks;

import com.orangehrm.driver.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/** Runs around every scenario: a fresh browser before, a screenshot on failure and cleanup after. */
public class Hooks {

    @Before
    public void startBrowser() {
        DriverFactory.start();
    }

    @After
    public void closeBrowser(Scenario scenario) {
        try {
            if (scenario.isFailed() && DriverFactory.isStarted()) {
                byte[] image = ((TakesScreenshot) DriverFactory.get()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(image, "image/png", scenario.getName());
            }
        } finally {
            DriverFactory.quit();
        }
    }
}
