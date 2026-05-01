package com.orangehrm.base;

import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.ExtentReportManager;
import com.orangehrm.utils.ScreenshotUtil;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.File;
import java.time.Duration;

/**
 * BaseClass - Parent class for all test classes.
 *
 * Responsibilities:
 *  - Launch and quit browser (@BeforeMethod / @AfterMethod)
 *  - Navigate to base URL
 *  - Capture screenshot on failure
 *  - Flush ExtentReports after suite
 */
public class BaseClass {

    protected WebDriver driver;
    protected WebDriverWait wait;

    @BeforeSuite
    public void setUpSuite() {
        // Create screenshot directory if not exists
        new File(ConfigReader.getScreenshotPath()).mkdirs();
        new File("test-output").mkdirs();
        ExtentReportManager.getInstance();
        System.out.println("=== OrangeHRM Automation Suite Started ===");
    }

    @BeforeMethod
    public void setUp(java.lang.reflect.Method method) {
        // Initialise driver based on browser config
        String browser = ConfigReader.getBrowser().toLowerCase();
        if (browser.equals("firefox")) {
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--start-maximized");
            options.addArguments("--disable-notifications");
            driver = new ChromeDriver(options);
        }

        driver.manage().timeouts().implicitlyWait(
                Duration.ofSeconds(ConfigReader.getImplicitWait()));
        driver.manage().window().maximize();

        wait = new WebDriverWait(driver,
                Duration.ofSeconds(ConfigReader.getExplicitWait()));

        driver.get(ConfigReader.getBaseUrl());

        // Create ExtentTest for this test method
        ExtentReportManager.createTest(method.getName());
        ExtentReportManager.getTest().info("Browser launched. Navigated to: " + ConfigReader.getBaseUrl());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        // On failure: capture screenshot and log to report
        if (result.getStatus() == ITestResult.FAILURE) {
            String screenshotPath = ScreenshotUtil.capture(driver, result.getName());
            ExtentReportManager.getTest().fail("TEST FAILED: " + result.getThrowable().getMessage());
            ExtentReportManager.getTest().addScreenCaptureFromPath(screenshotPath, "Failure Screenshot");
        } else if (result.getStatus() == ITestResult.SUCCESS) {
            ExtentReportManager.getTest().pass("TEST PASSED");
        } else {
            ExtentReportManager.getTest().skip("TEST SKIPPED");
        }

        if (driver != null) driver.quit();
    }

    @AfterSuite
    public void tearDownSuite() {
        ExtentReportManager.flushReports();
        System.out.println("=== Test Suite Completed. Report: test-output/ExtentReport.html ===");
    }
}
