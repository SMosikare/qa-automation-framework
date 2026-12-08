package com.qa.automation.actions;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.LoadState;
import com.microsoft.playwright.options.WaitForSelectorState;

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

    public void waitForVisible(Locator locator) {
        Objects.requireNonNull(locator, "locator must not be null")
                .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.VISIBLE));
    }

    public void waitForHidden(Locator locator) {
        Objects.requireNonNull(locator, "locator must not be null")
                .waitFor(new Locator.WaitForOptions().setState(WaitForSelectorState.HIDDEN));
    }

    public void waitForPageLoad() {
        page.waitForLoadState(LoadState.LOAD);
    }

    public void waitForUrl(String url) {
        page.waitForURL(Objects.requireNonNull(url, "url must not be null"));
    }
}
