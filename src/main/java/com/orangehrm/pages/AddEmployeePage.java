package com.orangehrm.pages;

import org.openqa.selenium.By;

/** PIM > Add Employee */
public class AddEmployeePage extends BasePage {

    private final By firstName = By.name("firstName");
    private final By lastName = By.name("lastName");
    private final By employeeId = inputByLabel("Employee Id");
    private final By saveButton = By.cssSelector("button[type='submit']");
    private final By requiredErrors =
            By.xpath("//span[contains(@class,'oxd-input-field-error-message')][normalize-space()='Required']");

    public void open() {
        open("/pim/addEmployee");
        visible(firstName);
    }

    public void addEmployee(String first, String last, String id) {
        type(firstName, first);
        type(lastName, last);
        type(employeeId, id);
        save();
    }

    public void save() {
        click(saveButton);
    }

    /** After a successful save OrangeHRM opens the new employee's Personal Details page. */
    public boolean isSaved() {
        return urlContains("/pim/viewPersonalDetails");
    }

    public boolean requiredErrorCountIs(int expected) {
        return becomesTrue(d -> d.findElements(requiredErrors).size() == expected);
    }
}
