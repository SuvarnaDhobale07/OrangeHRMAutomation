package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

/** The dashboard plus the side menu and top bar that surround every page after login. */
public class DashboardPage extends BasePage {

    private static final String PATH = "/dashboard/index";

    private final By header = By.cssSelector(".oxd-topbar-header-breadcrumb-module");
    private final By menuSearch = By.cssSelector(".oxd-main-menu-search input");
    private final By menuItems = By.cssSelector(".oxd-main-menu-item");
    private final By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
    private final By logout = By.cssSelector("a[href*='/auth/logout']");

    public void open() {
        open(PATH);
    }

    public boolean isOpen() {
        return urlContains(PATH) && headerIs("Dashboard");
    }

    public boolean headerIs(String expected) {
        return becomesTrue(d -> d.findElement(header).getText().trim().equals(expected));
    }

    public void openModule(String name) {
        click(By.xpath("//a[contains(@class,'oxd-main-menu-item')][normalize-space()='" + name + "']"));
    }

    public void searchMenu(String text) {
        type(menuSearch, text);
    }

    public boolean onlyMenuItemIs(String name) {
        return becomesTrue(d -> {
            List<WebElement> items = d.findElements(menuItems);
            return items.size() == 1 && items.get(0).getText().trim().equals(name);
        });
    }

    public void logout() {
        click(userDropdown);
        click(logout);
    }
}
