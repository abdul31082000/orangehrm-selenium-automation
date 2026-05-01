package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LeavePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ============================================================
 * LeaveTest - Test cases for OrangeHRM Leave Module
 * ============================================================
 *
 * REQUIREMENTS:
 *   REQ-LV-01: Leave module must be accessible from dashboard
 *   REQ-LV-02: Apply Leave page must load correctly
 *   REQ-LV-03: Leave list page must be accessible
 *   REQ-LV-04: Submitting empty apply leave form must show validation
 *
 * TEST CASES:
 * ┌──────────┬────────────────────────────────────────┬──────────────────┬──────────┐
 * │ TC ID    │ Test Case                              │ Expected         │ Type     │
 * ├──────────┼────────────────────────────────────────┼──────────────────┼──────────┤
 * │ TC_LV_01 │ Leave module loads from dashboard      │ Leave URL        │ Positive │
 * │ TC_LV_02 │ Apply Leave tab navigates correctly    │ applyLeave URL   │ Positive │
 * │ TC_LV_03 │ Leave List tab navigates correctly     │ viewLeaveList URL│ Positive │
 * │ TC_LV_04 │ Apply without filling shows validation │ Error shown      │ Negative │
 * └──────────┴────────────────────────────────────────┴──────────────────┴──────────┘
 */
public class LeaveTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private LeavePage leavePage;

    @BeforeMethod
    public void loginAndGoToLeave() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getAdminUsername(), ConfigReader.getAdminPassword());
        dashboardPage = new DashboardPage(driver);
        dashboardPage.clickLeaveMenu();
        leavePage = new LeavePage(driver);
    }

    // ── TC_LV_01 ──────────────────────────────────────────────────────
    @Test(groups = {"smoke", "regression"}, priority = 1,
          description = "TC_LV_01: Leave module loads from dashboard navigation")
    public void testLeaveModuleLoads() {
        ExtentReportManager.getTest().info("TC_LV_01: Verifying Leave module loads");

        boolean loaded = leavePage.isLeaveModuleLoaded();
        ExtentReportManager.getTest().info("Leave module loaded: " + loaded);

        Assert.assertTrue(loaded, "TC_LV_01 FAILED: Leave module did not load");
        ExtentReportManager.getTest().pass("TC_LV_01 PASSED: Leave module loaded from dashboard");
    }

    // ── TC_LV_02 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 2,
          description = "TC_LV_02: Apply Leave tab navigates to apply leave page")
    public void testApplyLeaveTabNavigation() {
        ExtentReportManager.getTest().info("TC_LV_02: Clicking Apply Leave tab");

        leavePage.clickApplyLeaveTab();
        boolean onApplyPage = leavePage.isApplyLeavePageLoaded();
        ExtentReportManager.getTest().info("On Apply Leave page: " + onApplyPage);

        Assert.assertTrue(onApplyPage,
                "TC_LV_02 FAILED: Expected Apply Leave page. URL: " + driver.getCurrentUrl());
        ExtentReportManager.getTest().pass("TC_LV_02 PASSED: Apply Leave tab navigated correctly");
    }

    // ── TC_LV_03 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 3,
          description = "TC_LV_03: Leave List tab navigates to leave list page")
    public void testLeaveListTabNavigation() {
        ExtentReportManager.getTest().info("TC_LV_03: Clicking Leave List tab");

        leavePage.clickLeaveListTab();
        boolean onListPage = leavePage.isLeaveListPageLoaded();
        ExtentReportManager.getTest().info("On Leave List page: " + onListPage);

        Assert.assertTrue(onListPage,
                "TC_LV_03 FAILED: Expected Leave List page. URL: " + driver.getCurrentUrl());
        ExtentReportManager.getTest().pass("TC_LV_03 PASSED: Leave List tab navigated correctly");
    }

    // ── TC_LV_04 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 4,
          description = "TC_LV_04: Submitting empty apply leave form shows validation error")
    public void testApplyLeaveWithoutFilling() {
        ExtentReportManager.getTest().info("TC_LV_04: Submitting apply leave form without filling");

        leavePage.clickApplyLeaveTab();
        leavePage.clickApplyWithoutFilling();

        boolean validationShown = leavePage.isValidationErrorShown();
        ExtentReportManager.getTest().info("Validation error shown: " + validationShown);

        Assert.assertTrue(validationShown,
                "TC_LV_04 FAILED: Expected validation error for empty form submission");
        ExtentReportManager.getTest().pass("TC_LV_04 PASSED: Validation error shown for empty leave form");
    }
}
