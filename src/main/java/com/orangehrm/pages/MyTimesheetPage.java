package com.orangehrm.pages;

import org.openqa.selenium.By;

/** Time > My Timesheets */
public class MyTimesheetPage extends BasePage {

    private final By period = By.cssSelector(".orangehrm-timeperiod-picker input");
    private final By status = By.cssSelector(".orangehrm-timesheet-footer--title p");

    /** The period is filled in after the page opens and looks like "2026-28-12 to 2027-03-01". */
    public boolean isPeriodShown() {
        return becomesTrue(d -> d.findElement(period).getAttribute("value").matches("\\S+ to \\S+"));
    }

    public boolean isStatusShown() {
        return becomesTrue(d -> d.findElement(status).getText().trim().matches("Status: \\S.*"));
    }
}
