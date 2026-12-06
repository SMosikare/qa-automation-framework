
package com.qa.tests;

import com.microsoft.playwright.Page;
import com.qa.automation.factory.BrowserFactory;
import com.qa.automation.utils.ScreenshotUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestResult;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class BaseTest {

    protected Page page;

    @BeforeMethod
    public void setUp() {
        BrowserFactory.launchBrowser();
        page = BrowserFactory.getPage();
    }

    @AfterMethod
    public void tearDown(ITestResult testResult) {
        try {
            if (testResult.getStatus() == ITestResult.FAILURE && page != null) {
                ScreenshotUtils.takeScreenshot(page, "Failure - " + testResult.getMethod().getMethodName());
            }
        } finally {
            BrowserFactory.closeBrowser();
            page = null;
        }
    }

    @AfterSuite(alwaysRun = true)
    public void generateAllureReport() {
        Path moduleDirectory = findTestModuleDirectory();
        System.out.println("Running `mvn allure:report` in " + moduleDirectory);

        ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", "mvn allure:report")
                .directory(moduleDirectory.toFile())
                .inheritIO();

        try {
            int exitCode = processBuilder.start().waitFor();
            if (exitCode != 0) {
                throw new IllegalStateException("`mvn allure:report` failed with exit code " + exitCode);
            }
        } catch (IOException e) {
            throw new IllegalStateException("Could not start `mvn allure:report`", e);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted while running `mvn allure:report`", e);
        }
    }

    private Path findTestModuleDirectory() {
        Path current = Path.of(System.getProperty("user.dir")).toAbsolutePath();
        while (current != null) {
            if (isTestModule(current)) {
                return current;
            }

            Path moduleDirectory = current.resolve("playwright-framework");
            if (isTestModule(moduleDirectory)) {
                return moduleDirectory;
            }
            current = current.getParent();
        }

        throw new IllegalStateException("Could not find the playwright test module from " + System.getProperty("user.dir"));
    }

    private boolean isTestModule(Path directory) {
        return Files.isRegularFile(directory.resolve("pom.xml"))
                && Files.isRegularFile(directory.resolve("src").resolve("test").resolve("resources").resolve("testng.xml"));
    }
}
