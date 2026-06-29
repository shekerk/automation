package com.mentormatch.automation.listeners;

import com.mentormatch.automation.driver.DriverFactory;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Captures a screenshot on every test failure and logs its path in the TestNG report.
 * Registered via testng.xml &lt;listeners&gt; so no annotation is needed on test classes.
 */
public class ScreenshotListener implements ITestListener {

    private static final String SCREENSHOT_DIR = "target/screenshots";
    private static final DateTimeFormatter FORMATTER =
            DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS");

    @Override
    public void onTestSuccess(ITestResult result) {
        captureScreenshot(result, "PASS");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        captureScreenshot(result, "FAIL");
    }

    private void captureScreenshot(ITestResult result, String status) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);

            Path dir = Paths.get(SCREENSHOT_DIR);
            Files.createDirectories(dir);

            String timestamp = LocalDateTime.now().format(FORMATTER);
            String className = result.getTestClass().getRealClass().getSimpleName();
            String methodName = result.getName();
            String fileName = String.format("%s_%s_%s_%s.png", status, className, methodName, timestamp);

            Path filePath = dir.resolve(fileName);
            Files.write(filePath, screenshot);

            System.out.println("[ScreenshotListener] " + status + " screenshot saved: "
                    + filePath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("[ScreenshotListener] Failed to save screenshot: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("[ScreenshotListener] Driver not available for screenshot: " + e.getMessage());
        }
    }
}
