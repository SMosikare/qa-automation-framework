package com.qa.automation.pages;

import com.microsoft.playwright.Page;
import com.qa.automation.locators.LoginLocators;

public class LoginPage extends BasePage {

    private final LoginLocators locators;

    public LoginPage(Page page) {
        super(page);
        this.locators = new LoginLocators(page);
    }

    public void enterUsername(String username) {
        actions.fill(locators.usernameInput(), username);
    }

    public void enterPassword(String password) {
        actions.fill(locators.passwordInput(), password);
    }

    public void clickLogin() {
        actions.click(locators.loginButton());
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public String getErrorMessage() {
        actions.waitForVisible(locators.errorMessage());
        return actions.textContent(locators.errorMessage());
    }

}