
package com.qa.tests;

import com.microsoft.playwright.Page;
import com.qa.automation.factory.BrowserFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    protected Page page;

    @BeforeMethod
    public void setUp() {
        BrowserFactory.launchBrowser();
        page = BrowserFactory.getPage();
    }

    @AfterMethod
    public void tearDown() {
        BrowserFactory.closeBrowser();
    }
}
