package com.qa.automation.locators;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public final class LoginLocators {

    private final Page page;

    public LoginLocators(Page page) {
        this.page = page;
    }

    public Locator usernameInput() {
        return page.locator("#user-name");
    }

    public Locator passwordInput() {
        return page.locator("#password");
    }

    public Locator loginButton() {
        return page.locator("#login-button");
    }

    public Locator errorMessage() {
        return page.locator("[data-test='error']");
    }
}
