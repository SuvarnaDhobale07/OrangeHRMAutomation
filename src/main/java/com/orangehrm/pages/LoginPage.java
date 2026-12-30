package com.orangehrm.pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    private static final String PATH = "/auth/login";

    private final By logo = By.cssSelector("img[alt='company-branding']");
    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By loginButton = By.cssSelector("button[type='submit']");
    private final By forgotPassword = By.cssSelector(".orangehrm-login-forgot-header");
    private final By errorAlert = By.cssSelector(".oxd-alert-content-text");

    public void open() {
        open(PATH);
        visible(username);
    }

    public void login(String user, String pass) {
        enterUsername(user);
        type(password, pass);
        clickLogin();
    }

    public void enterUsername(String user) {
        type(username, user);
    }

    public void clickLogin() {
        click(loginButton);
    }

    public void clickForgotPassword() {
        click(forgotPassword);
    }

    public boolean isOpen() {
        return urlContains(PATH) && isShown(loginButton);
    }

    public boolean isLogoShown() {
        return isShown(logo);
    }

    public boolean areFieldsShown() {
        return isShown(username) && isShown(password);
    }

    public boolean isPasswordMasked() {
        return "password".equals(visible(password).getAttribute("type"));
    }

    public String getErrorMessage() {
        return textOf(errorAlert);
    }

    /** Validation message under one field; label is "Username" or "Password". */
    public String getFieldError(String label) {
        return textOf(By.xpath("//label[normalize-space()='" + label + "']"
                + "/ancestor::div[contains(concat(' ',normalize-space(@class),' '),' oxd-input-group ')]"
                + "//span[contains(@class,'oxd-input-field-error-message')]"));
    }
}
