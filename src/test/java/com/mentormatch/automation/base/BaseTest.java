package com.mentormatch.automation.base;

import com.mentormatch.automation.config.ConfigReader;
import com.mentormatch.automation.driver.DriverFactory;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

/**
 * Every test class extends BaseTest.
 * It creates/quits the WebDriver around each test method so tests are isolated.
 * The baseUrl is read from config.properties but can be overridden by the
 * testng.xml &lt;parameter name="baseUrl"&gt; or -Dbase.url system property.
 */
public abstract class BaseTest {

    protected WebDriver driver;
    protected String baseUrl;

    @BeforeMethod(alwaysRun = true)
    public void setUp(ITestContext context) {
        // Prefer system property, then testng.xml parameter, then config.properties
        String paramUrl = context.getCurrentXmlTest().getParameter("baseUrl");
        baseUrl = System.getProperty("base.url",
                  paramUrl != null ? paramUrl : ConfigReader.getBaseUrl());

        driver = DriverFactory.createDriver();
        driver.get(baseUrl);
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        DriverFactory.quitDriver();
    }
}
