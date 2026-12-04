package com.qa.tests.login;

import com.qa.automation.pages.LoginPage;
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

        // Verify successful login
        Assert.assertTrue(
                page.url().contains("inventory.html"),
                "Login was unsuccessful"
        );
    }
}