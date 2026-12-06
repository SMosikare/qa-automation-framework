package com.qa.automation.pages;

import com.microsoft.playwright.Page;
import com.qa.automation.actions.BrowserActions;

public class BasePage {

    protected Page page;
    protected BrowserActions actions;

    public BasePage(Page page) {
        this.page = page;
        this.actions = new BrowserActions(page);
    }

    public void navigate(String url) {
        actions.navigate(url);
    }
}
