package com.orangehrm.steps;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.FormPage;
import com.orangehrm.pages.LeaveListPage;
import com.orangehrm.pages.MyTimesheetPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.SkipException;

import java.time.LocalDate;
import java.util.List;

import static org.testng.Assert.assertTrue;

public class QuickLaunchSteps {

    private final DashboardPage dashboardPage = new DashboardPage();
    private final FormPage formPage = new FormPage();
    private final LeaveListPage leaveListPage = new LeaveListPage();
    private final MyTimesheetPage myTimesheetPage = new MyTimesheetPage();

    @When("I open {string} from Quick Launch")
    public void openQuickLaunch(String name) {
        dashboardPage.openQuickLaunch(name);
    }

    @Given("the user has leave to apply for")
    public void userHasLeave() {
        if (!formPage.canApplyForLeave()) {
            throw new SkipException("The demo user has no leave balance, so the Apply Leave form is not shown");
        }
    }

    @When("I submit the form without filling it in")
    public void submitEmptyForm() {
        formPage.submit();
    }

    @When("I search the leave list from {string} to {string}")
    public void searchLeave(String from, String to) {
        leaveListPage.searchByDates(LocalDate.parse(from), LocalDate.parse(to));
    }

    @Then("Quick Launch shows these buttons:")
    public void quickLaunchShows(List<String> names) {
        assertTrue(dashboardPage.quickLaunchButtonsAre(names), "Quick Launch buttons are not " + names);
    }

    @Then("the page {string} opens with the title {string}")
    public void pageOpens(String path, String title) {
        assertTrue(dashboardPage.isPageOpen(path, title), "Page " + path + " with title " + title + " did not open");
    }

    @Then("these fields are marked Required:")
    public void fieldsAreRequired(List<String> labels) {
        assertTrue(formPage.requiredFieldsAre(labels), "Fields marked Required are not " + labels);
    }

    @Then("no leave records are found")
    public void noLeaveFound() {
        assertTrue(leaveListPage.isNoRecordsShown(), "'No Records Found' is not shown");
    }

    @Then("the leave search form is shown")
    public void leaveSearchFormIsShown() {
        assertTrue(leaveListPage.isSearchFormShown(), "Leave search form is not shown");
    }

    @Then("the leave results are loaded")
    public void leaveResultsAreLoaded() {
        assertTrue(leaveListPage.isResultsTableLoaded(), "Leave results did not load");
    }

    @Then("the current timesheet period is shown")
    public void timesheetPeriodIsShown() {
        assertTrue(myTimesheetPage.isPeriodShown(), "Timesheet period is not shown");
    }

    @Then("the timesheet status is shown")
    public void timesheetStatusIsShown() {
        assertTrue(myTimesheetPage.isStatusShown(), "Timesheet status is not shown");
    }
}
