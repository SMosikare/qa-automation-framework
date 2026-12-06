package com.qa.automation.utils;

import com.microsoft.playwright.Page;
import com.qa.automation.factory.BrowserFactory;
import io.qameta.allure.Allure;

import java.io.ByteArrayInputStream;
import java.util.Objects;

public final class ScreenshotUtils {

    private ScreenshotUtils() {
    }

    public static void takeScreenshot(String name) {
        Page page = BrowserFactory.getPage();
        if (page == null) {
            throw new IllegalStateException("No browser page is currently available");
        }

        takeScreenshot(page, name);
    }

    public static void takeScreenshot(Page page, String name) {
        Objects.requireNonNull(page, "page must not be null");
        Objects.requireNonNull(name, "screenshot name must not be null");

        byte[] screenshot = page.screenshot();
        Allure.addAttachment(name, "image/png", new ByteArrayInputStream(screenshot), ".png");
    }
}
