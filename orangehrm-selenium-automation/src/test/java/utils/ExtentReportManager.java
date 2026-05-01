package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * ExtentReportManager - Manages HTML test execution reports
 * Reports are saved in the /reports folder after test run
 */
public class ExtentReportManager {

    private static ExtentReports extent;

    // Thread-safe test instance for parallel execution
    private static ThreadLocal<ExtentTest> extentTest = new ThreadLocal<>();

    /**
     * Initialize ExtentReports - call once before all tests
     */
    public static ExtentReports getInstance() {
        if (extent == null) {
            ExtentSparkReporter reporter = new ExtentSparkReporter(
                ConfigReader.getReportsPath() + "OrangeHRM_TestReport.html"
            );
            reporter.config().setTheme(Theme.STANDARD);
            reporter.config().setDocumentTitle("OrangeHRM Automation Report");
            reporter.config().setReportName("OrangeHRM UI Test Results");
            reporter.config().setTimeStampFormat("dd-MM-yyyy HH:mm:ss");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Application", "OrangeHRM HR Portal");
            extent.setSystemInfo("Environment", "Demo/Testing");
            extent.setSystemInfo("Browser", ConfigReader.getBrowser());
            extent.setSystemInfo("Tester", "Abdul Basith");
        }
        return extent;
    }

    public static ExtentTest getTest() {
        return extentTest.get();
    }

    public static void setTest(ExtentTest test) {
        extentTest.set(test);
    }

    /**
     * Flush report - write all results to HTML file
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
