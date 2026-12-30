package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/** PIM > Employee List */
public class EmployeeListPage extends BasePage {

    private final By employeeId = inputByLabel("Employee Id");
    private final By searchButton = By.cssSelector("button[type='submit']");
    private final By rows = By.cssSelector(".oxd-table-card");
    private final By deleteIcon = By.cssSelector(".oxd-table-card button:has(.bi-trash)");
    private final By confirmDelete = By.cssSelector(".oxd-dialog-sheet .oxd-button--label-danger");
    private final By noRecords = By.xpath("//span[normalize-space()='No Records Found']");

    public void open() {
        open("/pim/viewEmployeeList");
        visible(employeeId);
    }

    public void searchById(String id) {
        type(employeeId, id);
        click(searchButton);
    }

    /** True once the table shows exactly one row and it holds the given id and last name. */
    public boolean onlyResultIs(String id, String lastName) {
        return becomesTrue(d -> {
            List<WebElement> found = d.findElements(rows);
            return found.size() == 1
                    && found.get(0).getText().contains(id)
                    && found.get(0).getText().contains(lastName);
        });
    }

    /** Refuses to delete unless the only row listed is the expected employee (the demo is shared). */
    public void deleteOnlyResult(String id, String lastName) {
        if (!onlyResultIs(id, lastName)) {
            throw new IllegalStateException("Employee " + id + " is not the only search result; not deleting");
        }
        click(deleteIcon);
        click(confirmDelete);
    }

    public boolean isNoRecordsShown() {
        return isShown(noRecords);
    }
}
