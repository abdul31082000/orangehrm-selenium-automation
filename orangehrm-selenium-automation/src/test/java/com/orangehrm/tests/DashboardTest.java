package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ============================================================
 * DashboardTest - Test cases for OrangeHRM Dashboard Module
 * ============================================================
 *
 * REQUIREMENTS:
 *   REQ-DASH-01: Dashboard must load after successful login
 *   REQ-DASH-02: All navigation menu items must be visible
 *   REQ-DASH-03: Clicking menu item must navigate to correct module
 *   REQ-DASH-04: Logout must redirect to login page
 *
 * TEST CASES:
 * ┌──────────┬────────────────────────────────────┬──────────────┬──────────┐
 * │ TC ID    │ Test Case                          │ Expected     │ Type     │
 * ├──────────┼────────────────────────────────────┼──────────────┼──────────┤
 * │ TC_DS_01 │ Dashboard loads after valid login  │ Title shown  │ Positive │
 * │ TC_DS_02 │ Navigation menu items are visible  │ Menu present │ Positive │
 * │ TC_DS_03 │ Click PIM navigates to PIM module  │ PIM URL      │ Positive │
 * │ TC_DS_04 │ Logout redirects to login page     │ Login URL    │ Positive │
 * └──────────┴────────────────────────────────────┴──────────────┴──────────┘
 */
public class DashboardTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @BeforeMethod
    public void loginFirst() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getAdminUsername(), ConfigReader.getAdminPassword());
        dashboardPage = new DashboardPage(driver);
    }

    // ── TC_DS_01 ──────────────────────────────────────────────────────
    @Test(groups = {"smoke", "regression"}, priority = 1,
          description = "TC_DS_01: Dashboard loads with correct title after login")
    public void testDashboardLoads() {
        ExtentReportManager.getTest().info("TC_DS_01: Verifying dashboard title after login");

        boolean loaded = dashboardPage.isDashboardLoaded();
        ExtentReportManager.getTest().info("Dashboard loaded: " + loaded);

        Assert.assertTrue(loaded, "TC_DS_01 FAILED: Dashboard did not load correctly");
        ExtentReportManager.getTest().pass("TC_DS_01 PASSED: Dashboard loaded with correct title");
    }

    // ── TC_DS_02 ──────────────────────────────────────────────────────
    @Test(groups = {"smoke", "regression"}, priority = 2,
          description = "TC_DS_02: All main navigation menu items are visible")
    public void testMenuItemsVisible() {
        ExtentReportManager.getTest().info("TC_DS_02: Verifying navigation menu items");

        int count = dashboardPage.getMenuItemCount();
        ExtentReportManager.getTest().info("Menu items found: " + count);

        Assert.assertTrue(count >= 5,
                "TC_DS_02 FAILED: Expected at least 5 menu items, found: " + count);
        ExtentReportManager.getTest().pass("TC_DS_02 PASSED: " + count + " menu items visible");
    }

    // ── TC_DS_03 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 3,
          description = "TC_DS_03: Clicking PIM menu navigates to PIM module")
    public void testNavigateToPim() {
        ExtentReportManager.getTest().info("TC_DS_03: Clicking PIM menu item");

        dashboardPage.clickPimMenu();
        String currentUrl = driver.getCurrentUrl();
        ExtentReportManager.getTest().info("Current URL after PIM click: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("pim"),
                "TC_DS_03 FAILED: Expected PIM URL. Got: " + currentUrl);
        ExtentReportManager.getTest().pass("TC_DS_03 PASSED: Navigation to PIM module successful");
    }

    // ── TC_DS_04 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 4,
          description = "TC_DS_04: Logout redirects to login page")
    public void testLogout() {
        ExtentReportManager.getTest().info("TC_DS_04: Testing logout functionality");

        dashboardPage.logout();
        boolean onLoginPage = dashboardPage.isLoginPageAfterLogout();
        ExtentReportManager.getTest().info("On login page after logout: " + onLoginPage);

        Assert.assertTrue(onLoginPage,
                "TC_DS_04 FAILED: Should redirect to login page after logout");
        ExtentReportManager.getTest().pass("TC_DS_04 PASSED: Logout redirected to login page correctly");
    }
}
