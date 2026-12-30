package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/** Admin > User Management > Users */
public class SystemUsersPage extends BasePage {

    private final By username = inputByLabel("Username");
    private final By searchButton = By.cssSelector("button[type='submit']");
    /** Second column; the first one is the checkbox. */
    private final By usernameCells = By.cssSelector(".oxd-table-card .oxd-table-cell:nth-child(2)");

    public void open() {
        open("/admin/viewSystemUsers");
        visible(username);
    }

    public void searchByUsername(String name) {
        type(username, name);
        click(searchButton);
    }

    public boolean onlyResultIs(String name) {
        return becomesTrue(d -> {
            List<WebElement> cells = d.findElements(usernameCells);
            return cells.size() == 1 && cells.get(0).getText().trim().equalsIgnoreCase(name);
        });
    }
}
