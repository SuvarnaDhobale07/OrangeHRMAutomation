package com.orangehrm.steps;

import com.orangehrm.pages.DashboardPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class NavigationSteps {

    private final DashboardPage dashboardPage = new DashboardPage();

    @When("I open {string} from the side menu")
    public void openModule(String module) {
        dashboardPage.openModule(module);
    }

    @When("I search the side menu for {string}")
    public void searchMenu(String text) {
        dashboardPage.searchMenu(text);
    }

    @Then("the page header is {string}")
    public void headerIs(String header) {
        assertTrue(dashboardPage.headerIs(header), "Page header is not " + header);
    }

    @Then("only {string} is listed in the side menu")
    public void onlyMenuItemIs(String item) {
        assertTrue(dashboardPage.onlyMenuItemIs(item), "Side menu does not list only " + item);
    }
}
