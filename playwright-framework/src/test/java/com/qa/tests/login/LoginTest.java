package com.qa.tests.login;

import com.qa.automation.pages.LoginPage;
import com.qa.automation.utils.ScreenshotUtils;
import com.qa.tests.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void verifySuccessfulLogin() {

        // Open the application
        page.navigate("https://www.saucedemo.com/");

        // Create the LoginPage object
        LoginPage loginPage = new LoginPage(page);

        // Enter login credentials
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");

        // Click the login button
        loginPage.clickLogin();

        ScreenshotUtils.takeScreenshot(page, "Application after successful login");

        // Verify successful login
        Assert.assertTrue(
                page.url().contains("inventory.html"),
                "Login was unsuccessful"
        );
    }

    @Test
    public void verifyLoginWithInvalidCredentials() {

        // Open the application
        page.navigate("https://www.saucedemo.com/");

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(page);

        // Enter invalid credentials
        loginPage.enterUsername("invalid_user");
        loginPage.enterPassword("wrong_password");

        // Click login
        loginPage.clickLogin();

        // Capture the error message
        String actualErrorMessage = loginPage.getErrorMessage();

        ScreenshotUtils.takeScreenshot(page, "Invalid login validation message");

        // Verify the expected error message
        Assert.assertTrue(
                actualErrorMessage.contains(
                        "Username and password do not match"
                ),
                "Expected login error message was not displayed"
        );
    }
}