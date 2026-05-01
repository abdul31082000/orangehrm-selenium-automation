package base;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.*;
import utils.ConfigReader;
import utils.ExtentReportManager;
import utils.ScreenshotUtil;

import java.time.Duration;

/**
 * BaseClass - Parent class for all test classes
 *
 * Responsibilities:
 *  - Launch and quit browser (BeforeMethod / AfterMethod)
 *  - Initialize ExtentReports (BeforeSuite / AfterSuite)
 *  - Capture screenshot on test failure
 *  - Provide shared WebDriver and Wait to all tests
 */
public class BaseClass {

    // Shared across all test classes
    public WebDriver driver;
    public WebDriverWait wait;

    // ─── SUITE LEVEL: Run once before/after ALL tests ────────────────

    @BeforeSuite
    public void initReport() {
        // Initialize ExtentReports before any test runs
        ExtentReportManager.getInstance();
        System.out.println("===== OrangeHRM Automation Suite Started =====");
    }

    @AfterSuite
    public void flushReport() {
        // Write all results to HTML report file
        ExtentReportManager.flushReport();
        System.out.println("===== OrangeHRM Automation Suite Finished =====");
        System.out.println("Report saved to: " + ConfigReader.getReportsPath());
    }

    // ─── METHOD LEVEL: Run before/after EACH test method ────────────

    @BeforeMethod
    public void setUp() {
        // Read browser from config.properties
        String browser = ConfigReader.getBrowser().toLowerCase();

        switch (browser) {
            case "chrome":
                WebDriverManager.chromedriver().setup();
                ChromeOptions options = new ChromeOptions();
                // Remove for headed mode during debugging
                // options.addArguments("--headless");
                driver = new ChromeDriver(options);
                break;

            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
                break;

            case "edge":
                WebDriverManager.edgedriver().setup();
                driver = new EdgeDriver();
                break;

            default:
                throw new RuntimeException("Browser '" + browser + "' not supported. Use chrome/firefox/edge");
        }

        // Browser settings
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(
            Duration.ofSeconds(ConfigReader.getImplicitWait())
        );

        // Initialize explicit wait
        wait = new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getExplicitWait()));

        // Open OrangeHRM
        driver.get(ConfigReader.getBaseUrl());
        System.out.println("Browser launched. URL: " + ConfigReader.getBaseUrl());
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        ExtentTest test = ExtentReportManager.getTest();

        // Handle test result
        if (result.getStatus() == ITestResult.FAILURE) {
            // Capture screenshot on failure
            String screenshotPath = ScreenshotUtil.captureScreenshot(driver, result.getName());

            if (test != null) {
                test.log(Status.FAIL, "TEST FAILED: " + result.getThrowable().getMessage());
                test.addScreenCaptureFromPath("../../" + screenshotPath, "Failure Screenshot");
            }
            System.out.println("FAILED: " + result.getName());

        } else if (result.getStatus() == ITestResult.SUCCESS) {
            if (test != null) test.log(Status.PASS, "TEST PASSED");
            System.out.println("PASSED: " + result.getName());

        } else if (result.getStatus() == ITestResult.SKIP) {
            if (test != null) test.log(Status.SKIP, "TEST SKIPPED");
            System.out.println("SKIPPED: " + result.getName());
        }

        // Close browser
        if (driver != null) {
            driver.quit();
        }
    }
}
