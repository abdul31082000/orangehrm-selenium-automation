package tests;

import base.BaseClass;
import com.aventstack.extentreports.ExtentTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.DashboardPage;
import pages.LeavePage;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentReportManager;

import java.time.Duration;

/**
 * LeaveTest - Test cases for Leave Management Module
 *
 * Test Scenario: Verify leave application and viewing
 *    works correctly in OrangeHRM Leave module.
 *
 * Test Cases:
 *  TC_LEAVE_01 - Apply Leave page loads correctly
 *  TC_LEAVE_02 - My Leave List page loads correctly
 *  TC_LEAVE_03 - Leave list shows records or No Records message
 */
public class LeaveTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private LeavePage leavePage;

    @BeforeMethod
    public void loginAndGoToLeave() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());

        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToLeave();

        leavePage = new LeavePage(driver);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LEAVE_01: Apply Leave Page Loads
    // Requirement: Clicking Apply in Leave module shows Apply Leave page
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          groups = {"Smoke", "Regression"},
          description = "TC_LEAVE_01: Apply Leave page loads correctly")
    public void tc01_applyLeavePageLoads() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LEAVE_01 - Apply Leave Page Loads");
        ExtentReportManager.setTest(test);

        test.info("Clicking Apply Leave link");
        leavePage.clickApplyLeaveLink();

        boolean isPageDisplayed = leavePage.isApplyLeavePageDisplayed();
        test.info("Apply Leave page displayed: " + isPageDisplayed);

        Assert.assertTrue(isPageDisplayed,
            "Apply Leave page should be displayed after clicking Apply");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LEAVE_02: My Leave List Page Loads
    // Requirement: My Leave List page must load with correct header
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          groups = {"Smoke", "Regression"},
          description = "TC_LEAVE_02: My Leave List page loads correctly")
    public void tc02_myLeaveListPageLoads() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LEAVE_02 - My Leave List Page Loads");
        ExtentReportManager.setTest(test);

        test.info("Clicking My Leave link");
        leavePage.clickMyLeaveLink();

        boolean isPageDisplayed = leavePage.isMyLeaveListPageDisplayed();
        test.info("My Leave List page displayed: " + isPageDisplayed);

        Assert.assertTrue(isPageDisplayed,
            "My Leave List page should display with correct header");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LEAVE_03: Leave List Shows Data or No Records
    // Requirement: List must either show records OR "No Records Found"
    //              — it must NOT be a blank/broken page
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          groups = {"Regression"},
          description = "TC_LEAVE_03: Leave list shows records or No Records Found message")
    public void tc03_leaveListShowsRecordsOrNoRecordsMessage() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LEAVE_03 - Leave List Content Validation");
        ExtentReportManager.setTest(test);

        test.info("Navigating to My Leave list");
        leavePage.clickMyLeaveLink();

        // Wait for page to load
        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        int rowCount = leavePage.getLeaveRowCount();
        boolean noRecordsShown = leavePage.isNoRecordsFoundDisplayed();

        test.info("Leave rows: " + rowCount + " | No Records shown: " + noRecordsShown);

        // Either rows exist OR "No Records Found" is shown — both are valid
        Assert.assertTrue(rowCount > 0 || noRecordsShown,
            "Leave list must show records or display 'No Records Found' — page must not be blank");
    }
}
