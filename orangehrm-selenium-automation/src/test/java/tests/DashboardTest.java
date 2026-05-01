package tests;

import base.BaseClass;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentReportManager;

/**
 * DashboardTest - Test cases for OrangeHRM Dashboard Module
 *
 * Test Scenario: Verify Dashboard loads correctly after login
 *    and navigation menu is accessible.
 *
 * Test Cases:
 *  TC_DASH_01 - Dashboard page loads with correct header after login
 *  TC_DASH_02 - Navigation menu has all expected items visible
 */
public class DashboardTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeMethod
    public void loginFirst() {
        // Login is required before testing Dashboard
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());
        dashboardPage = new DashboardPage(driver);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_DASH_01: Dashboard Header Verification
    // Requirement: Dashboard page must load with "Dashboard" header
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          groups = {"Smoke", "Regression"},
          description = "TC_DASH_01: Dashboard header shows 'Dashboard' after login")
    public void tc01_dashboardHeaderIsVisible() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_DASH_01 - Dashboard Header Visible");
        ExtentReportManager.setTest(test);

        boolean isDisplayed = dashboardPage.isDashboardPageDisplayed();
        String headerText = dashboardPage.getDashboardHeaderText();

        test.info("Dashboard displayed: " + isDisplayed);
        test.info("Header text: " + headerText);

        Assert.assertTrue(isDisplayed, "Dashboard page should be displayed after login");
        Assert.assertEquals(headerText, "Dashboard", "Header text should be 'Dashboard'");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_DASH_02: Navigation Menu Item Count
    // Requirement: Navigation menu must have at least 8 items
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          groups = {"Regression"},
          description = "TC_DASH_02: Navigation menu has sufficient items")
    public void tc02_navigationMenuHasRequiredItems() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_DASH_02 - Navigation Menu Items");
        ExtentReportManager.setTest(test);

        int menuCount = dashboardPage.getNavMenuItemCount();
        test.info("Navigation menu items found: " + menuCount);

        // OrangeHRM has Admin, PIM, Leave, Time, Recruitment, My Info, Performance, Directory, Maintenance, Buzz
        Assert.assertTrue(menuCount >= 8,
            "Navigation menu should have at least 8 items. Found: " + menuCount);
    }
}
