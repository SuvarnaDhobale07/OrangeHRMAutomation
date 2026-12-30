package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/** Leave > Leave List and Leave > My Leave, which share the same search form and results table. */
public class LeaveListPage extends BasePage {

    private final By fromDate = inputByLabel("From Date");
    private final By toDate = inputByLabel("To Date");
    private final By searchButton = By.cssSelector(".oxd-form button[type='submit']");

    public void searchByDates(LocalDate from, LocalDate to) {
        typeDate(fromDate, from);
        typeDate(toDate, to);
        click(searchButton);
    }

    public boolean isSearchFormShown() {
        return isShown(fromDate) && isShown(toDate) && isShown(searchButton);
    }

    public boolean isResultsTableLoaded() {
        return areResultsLoaded();
    }

    /**
     * The date format is a site setting, so it is read from the placeholder (for example yyyy-dd-mm).
     * Tab closes the calendar and makes the form accept the value.
     */
    private void typeDate(By field, LocalDate date) {
        String format = visible(field).getAttribute("placeholder").replace("mm", "MM");
        type(field, date.format(DateTimeFormatter.ofPattern(format)));
        visible(field).sendKeys(Keys.TAB);
    }
}
