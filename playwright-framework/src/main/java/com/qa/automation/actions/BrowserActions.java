package com.qa.automation.actions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

import java.util.Objects;

public class BrowserActions {

    private final Page page;

    public BrowserActions(Page page) {
        this.page = Objects.requireNonNull(page, "page must not be null");
    }

    public void navigate(String url) {
        page.navigate(url);
    }

    public void click(Locator locator) {
        Objects.requireNonNull(locator, "locator must not be null").click();
    }

    public void fill(Locator locator, String value) {
        Objects.requireNonNull(locator, "locator must not be null").fill(value);
    }

    public String textContent(Locator locator) {
        return Objects.requireNonNull(locator, "locator must not be null").textContent();
    }
}
