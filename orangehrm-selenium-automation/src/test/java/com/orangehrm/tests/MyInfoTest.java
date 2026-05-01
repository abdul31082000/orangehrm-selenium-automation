package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.MyInfoPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ============================================================
 * MyInfoTest - Test cases for OrangeHRM My Info Module
 * ============================================================
 *
 * REQUIREMENTS:
 *   REQ-MI-01: My Info page must load after navigation
 *   REQ-MI-02: Personal details section (First Name) must be visible
 *   REQ-MI-03: First name field must show current logged-in user's name
 *
 * TEST CASES:
 * ┌──────────┬────────────────────────────────────────┬──────────────────┬──────────┐
 * │ TC ID    │ Test Case                              │ Expected         │ Type     │
 * ├──────────┼────────────────────────────────────────┼──────────────────┼──────────┤
 * │ TC_MI_01 │ My Info page loads after navigation   │ myInfo in URL    │ Positive │
 * │ TC_MI_02 │ First Name field is visible            │ Field displayed  │ Positive │
 * │ TC_MI_03 │ First Name field is pre-filled         │ Non-empty value  │ Positive │
 * └──────────┴────────────────────────────────────────┴──────────────────┴──────────┘
 */
public class MyInfoTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private MyInfoPage myInfoPage;

    @BeforeMethod
    public void loginAndGoToMyInfo() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getAdminUsername(), ConfigReader.getAdminPassword());
        dashboardPage = new DashboardPage(driver);
        dashboardPage.clickMyInfoMenu();
        myInfoPage = new MyInfoPage(driver);
    }

    // ── TC_MI_01 ──────────────────────────────────────────────────────
    @Test(groups = {"smoke", "regression"}, priority = 1,
          description = "TC_MI_01: My Info page loads after clicking My Info from menu")
    public void testMyInfoPageLoads() {
        ExtentReportManager.getTest().info("TC_MI_01: Verifying My Info page loads");

        boolean loaded = myInfoPage.isMyInfoPageLoaded();
        ExtentReportManager.getTest().info("My Info page loaded: " + loaded);

        Assert.assertTrue(loaded, "TC_MI_01 FAILED: My Info page did not load");
        ExtentReportManager.getTest().pass("TC_MI_01 PASSED: My Info page loaded successfully");
    }

    // ── TC_MI_02 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 2,
          description = "TC_MI_02: First Name field is visible in personal details section")
    public void testFirstNameFieldVisible() {
        ExtentReportManager.getTest().info("TC_MI_02: Checking First Name field visibility");

        boolean visible = myInfoPage.isFirstNameFieldVisible();
        ExtentReportManager.getTest().info("First Name field visible: " + visible);

        Assert.assertTrue(visible,
                "TC_MI_02 FAILED: First Name field not visible on My Info page");
        ExtentReportManager.getTest().pass("TC_MI_02 PASSED: First Name field visible in personal details");
    }

    // ── TC_MI_03 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 3,
          description = "TC_MI_03: First Name field is pre-filled with user's name")
    public void testFirstNamePreFilled() {
        ExtentReportManager.getTest().info("TC_MI_03: Checking First Name field is pre-filled");

        String firstName = myInfoPage.getFirstNameValue();
        ExtentReportManager.getTest().info("First Name value found: '" + firstName + "'");

        Assert.assertFalse(firstName.isEmpty(),
                "TC_MI_03 FAILED: First Name field is empty — expected pre-filled value");
        ExtentReportManager.getTest().pass("TC_MI_03 PASSED: First Name pre-filled with: " + firstName);
    }
}
