package com.orangehrm.pages;

import org.openqa.selenium.By;

import java.util.List;

/** What the Assign Leave, Apply Leave and Timesheets forms have in common. */
public class FormPage extends BasePage {

    private final By submitButton = By.cssSelector(".oxd-form button[type='submit']");
    private final By noLeaveBalance = By.xpath("//p[contains(normalize-space(),'No Leave Types with Leave Balance')]");
    private final By groupsWithError = By.cssSelector(".oxd-input-group:has(.oxd-input-field-error-message)");
    private final By label = By.cssSelector("label");
    private final By error = By.cssSelector(".oxd-input-field-error-message");

    public void submit() {
        click(submitButton);
    }

    /** False when OrangeHRM shows a message instead of the form because the user has no leave to apply for. */
    public boolean canApplyForLeave() {
        becomesTrue(d -> !d.findElements(submitButton).isEmpty() || !d.findElements(noLeaveBalance).isEmpty());
        return driver.findElements(noLeaveBalance).isEmpty();
    }

    public boolean requiredFieldsAre(List<String> labels) {
        return becomesTrue(d -> d.findElements(groupsWithError).stream()
                .filter(group -> group.findElement(error).getText().trim().equals("Required"))
                .map(group -> group.findElement(label).getText().trim()).toList().equals(labels));
    }
}
