package com.orangehrm.steps;

import com.orangehrm.config.Config;
import com.orangehrm.driver.SavedLogin;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.ResetPasswordPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

/** Cucumber creates a new instance per scenario, after the browser has been started in Hooks. */
public class LoginSteps {

    private final LoginPage loginPage = new LoginPage();
    private final DashboardPage dashboardPage = new DashboardPage();
    private final ResetPasswordPage resetPasswordPage = new ResetPasswordPage();

    @Given("I am on the login page")
    public void openLoginPage() {
        loginPage.open();
    }

    /** Logs in once per test run; later scenarios reuse that login in their own browser. */
    @Given("I am logged in")
    public void loggedIn() {
        if (!reuseSavedLogin()) {
            logInOnce();
        }
        dashboardOpens();
    }

    /** Synchronized, so parallel scenarios wait for the first login instead of each doing their own. */
    private void logInOnce() {
        synchronized (SavedLogin.class) {
            if (reuseSavedLogin()) {
                return;
            }
            loginPage.open();
            logInWithValidCredentials();
            dashboardOpens();
            SavedLogin.save();
        }
    }

    private boolean reuseSavedLogin() {
        return SavedLogin.restore() && dashboardPage.openIfLoggedIn();
    }

    @When("I log in with valid credentials")
    public void logInWithValidCredentials() {
        loginPage.login(Config.get("username"), Config.get("password"));
    }

    @When("I log in with username {string} and password {string}")
    public void logIn(String username, String password) {
        loginPage.login(username, password);
    }

    @When("I enter the username {string}")
    public void enterUsername(String username) {
        loginPage.enterUsername(username);
    }

    @When("I click Login")
    public void clickLogin() {
        loginPage.clickLogin();
    }

    @When("I click the forgot password link")
    public void clickForgotPassword() {
        loginPage.clickForgotPassword();
    }

    @When("I log out")
    public void logOut() {
        dashboardPage.logout();
    }

    @When("I open the dashboard link directly")
    public void openDashboardDirectly() {
        dashboardPage.open();
    }

    @Then("the company logo is shown")
    public void logoIsShown() {
        assertTrue(loginPage.isLogoShown(), "Company logo is not shown");
    }

    @Then("the username and password fields are shown")
    public void fieldsAreShown() {
        assertTrue(loginPage.areFieldsShown(), "Username or password field is not shown");
    }

    @Then("the password field hides what is typed")
    public void passwordIsMasked() {
        assertTrue(loginPage.isPasswordMasked(), "Password field is not masked");
    }

    @Then("I see {string} under {string}")
    public void fieldErrorIs(String message, String field) {
        assertEquals(loginPage.getFieldError(field), message);
    }

    @Then("I see the login error {string}")
    public void loginErrorIs(String message) {
        assertEquals(loginPage.getErrorMessage(), message);
    }

    @Then("the {string} page opens")
    public void resetPageOpens(String title) {
        assertTrue(resetPasswordPage.isOpen(), "Reset password page did not open");
        assertEquals(resetPasswordPage.getTitle(), title);
    }

    @Then("the dashboard opens")
    public void dashboardOpens() {
        assertTrue(dashboardPage.isOpen(), "Dashboard did not open");
    }

    @Then("I am still on the login page")
    @Then("I am on the login page again")
    public void loginPageIsOpen() {
        assertTrue(loginPage.isOpen(), "Login page is not open");
    }
}
