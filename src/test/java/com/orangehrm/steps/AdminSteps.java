package com.orangehrm.steps;

import com.orangehrm.config.Config;
import com.orangehrm.pages.SystemUsersPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertTrue;

public class AdminSteps {

    private final SystemUsersPage systemUsersPage = new SystemUsersPage();

    @When("I search system users for the logged in username")
    public void searchLoggedInUser() {
        systemUsersPage.open();
        systemUsersPage.searchByUsername(Config.get("username"));
    }

    @Then("only that system user is listed")
    public void onlyThatUserIsListed() {
        assertTrue(systemUsersPage.onlyResultIs(Config.get("username")), "Search did not return only that user");
    }
}
