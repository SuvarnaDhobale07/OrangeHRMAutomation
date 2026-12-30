package com.orangehrm.pages;

import org.openqa.selenium.By;

public class ResetPasswordPage extends BasePage {

    private final By title = By.cssSelector(".orangehrm-forgot-password-title");

    public boolean isOpen() {
        return urlContains("/auth/requestPasswordResetCode");
    }

    public String getTitle() {
        return textOf(title);
    }
}
