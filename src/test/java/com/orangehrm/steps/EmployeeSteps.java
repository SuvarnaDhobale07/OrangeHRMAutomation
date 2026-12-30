package com.orangehrm.steps;

import com.orangehrm.pages.AddEmployeePage;
import com.orangehrm.pages.EmployeeListPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.concurrent.ThreadLocalRandom;

import static org.testng.Assert.assertTrue;

public class EmployeeSteps {

    private static final String FIRST_NAME = "Auto";

    private final AddEmployeePage addEmployeePage = new AddEmployeePage();
    private final EmployeeListPage employeeListPage = new EmployeeListPage();

    // Unique per scenario, because the demo site is shared. OrangeHRM allows 10 characters for the id.
    private final String employeeId = "A" + ThreadLocalRandom.current().nextInt(10_000_000, 100_000_000);
    private final String lastName = "Test" + employeeId;

    @When("I add a new employee with a unique id")
    public void addEmployee() {
        addEmployeePage.open();
        addEmployeePage.addEmployee(FIRST_NAME, lastName, employeeId);
    }

    @When("I save the add employee form without names")
    public void saveWithoutNames() {
        addEmployeePage.open();
        addEmployeePage.save();
    }

    @When("I search for that employee by id")
    public void searchForThatEmployee() {
        searchById(employeeId);
    }

    @When("I search for the employee id {string}")
    public void searchById(String id) {
        employeeListPage.open();
        employeeListPage.searchById(id);
    }

    @When("I delete that employee")
    public void deleteEmployee() {
        employeeListPage.deleteOnlyResult(employeeId, lastName);
        assertTrue(employeeListPage.isNoRecordsShown(), "Employee is still listed after deleting");
    }

    @Then("the employee is saved")
    public void employeeIsSaved() {
        assertTrue(addEmployeePage.isSaved(), "Personal details page did not open after saving");
    }

    @Then("only that employee is listed")
    public void onlyThatEmployeeIsListed() {
        assertTrue(employeeListPage.onlyResultIs(employeeId, lastName),
                "Search did not return only employee " + employeeId);
    }

    @Then("no records are found")
    public void noRecordsAreFound() {
        assertTrue(employeeListPage.isNoRecordsShown(), "'No Records Found' is not shown");
    }

    @Then("{int} required field messages are shown")
    public void requiredMessagesAreShown(int count) {
        assertTrue(addEmployeePage.requiredErrorCountIs(count), "Expected " + count + " 'Required' messages");
    }
}
