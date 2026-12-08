package com.qa.tests.login;

import com.qa.automation.pages.LoginPage;
import com.qa.automation.utils.ScreenshotUtils;
import com.qa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    private static final String LOGIN_URL = "https://www.saucedemo.com/";

    private LoginPage loginPage;

    @BeforeMethod
    public void openLoginPage() {
        loginPage = new LoginPage(page);
        loginPage.navigate(LOGIN_URL);
    }

    @Test
    public void verifySuccessfulLogin() {
        loginPage.login("standard_user", "secret_sauce");

        ScreenshotUtils.takeScreenshot(page, "Application after successful login");

        Assert.assertTrue(
                page.url().contains("inventory.html"),
                "Login was unsuccessful"
        );
    }

    @Test
    public void verifyLoginWithInvalidCredentials() {
        loginPage.login("invalid_user", "wrong_password");

        String actualErrorMessage = loginPage.getErrorMessage();

        ScreenshotUtils.takeScreenshot(page, "Invalid login validation message");

        Assert.assertTrue(
                actualErrorMessage.contains(
                        "Username and password do not match"
                ),
                "Expected login error message was not displayed"
        );
    }
}