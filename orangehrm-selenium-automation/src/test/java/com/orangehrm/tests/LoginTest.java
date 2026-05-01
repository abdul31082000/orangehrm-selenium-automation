package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ============================================================
 * LoginTest - Test cases for OrangeHRM Login Module
 * ============================================================
 *
 * REQUIREMENTS:
 *   REQ-LOGIN-01: System must allow login with valid credentials
 *   REQ-LOGIN-02: System must reject invalid password with error message
 *   REQ-LOGIN-03: Username field must not accept empty input
 *   REQ-LOGIN-04: Password field must not accept empty input
 *   REQ-LOGIN-05: Both fields empty must show required validation
 *
 * TEST SCENARIOS & TEST CASES:
 * ┌──────────┬──────────────────────────────────┬──────────────┬──────────┐
 * │ TC ID    │ Test Case                        │ Expected     │ Type     │
 * ├──────────┼──────────────────────────────────┼──────────────┼──────────┤
 * │ TC_LG_01 │ Valid username & password        │ Dashboard    │ Positive │
 * │ TC_LG_02 │ Valid username, wrong password   │ Error msg    │ Negative │
 * │ TC_LG_03 │ Empty username, valid password   │ Required msg │ Negative │
 * │ TC_LG_04 │ Valid username, empty password   │ Required msg │ Negative │
 * │ TC_LG_05 │ Wrong username & wrong password  │ Error msg    │ Negative │
 * └──────────┴──────────────────────────────────┴──────────────┴──────────┘
 */
public class LoginTest extends BaseClass {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    // ── TC_LG_01 ──────────────────────────────────────────────────────
    @Test(groups = {"smoke", "regression"}, priority = 1,
          description = "TC_LG_01: Valid login should redirect to Dashboard")
    public void testValidLogin() {
        ExtentReportManager.getTest().info("TC_LG_01: Testing valid login credentials");

        loginPage.login(ConfigReader.getAdminUsername(), ConfigReader.getAdminPassword());

        boolean isDashboard = loginPage.isDashboardDisplayed();
        ExtentReportManager.getTest().info("Dashboard displayed: " + isDashboard);

        Assert.assertTrue(isDashboard,
                "TC_LG_01 FAILED: Dashboard not displayed after valid login");
        ExtentReportManager.getTest().pass("TC_LG_01 PASSED: Login successful, Dashboard loaded");
    }

    // ── TC_LG_02 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 2,
          description = "TC_LG_02: Invalid password should show error message")
    public void testInvalidPassword() {
        ExtentReportManager.getTest().info("TC_LG_02: Testing login with wrong password");

        loginPage.login(ConfigReader.getAdminUsername(), "wrongPassword@123");

        String error = loginPage.getErrorMessage();
        ExtentReportManager.getTest().info("Error message received: " + error);

        Assert.assertTrue(error.contains("Invalid credentials"),
                "TC_LG_02 FAILED: Expected 'Invalid credentials' error. Got: " + error);
        Assert.assertTrue(loginPage.isLoginPageDisplayed(),
                "TC_LG_02 FAILED: Should remain on login page");
        ExtentReportManager.getTest().pass("TC_LG_02 PASSED: Invalid credentials error shown correctly");
    }

    // ── TC_LG_03 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 3,
          description = "TC_LG_03: Empty username should show required validation")
    public void testEmptyUsername() {
        ExtentReportManager.getTest().info("TC_LG_03: Testing login with empty username");

        loginPage.login("", ConfigReader.getAdminPassword());

        String validation = loginPage.getValidationMessage();
        ExtentReportManager.getTest().info("Validation message: " + validation);

        Assert.assertTrue(validation.contains("Required"),
                "TC_LG_03 FAILED: Expected 'Required' validation. Got: " + validation);
        ExtentReportManager.getTest().pass("TC_LG_03 PASSED: Empty username validation shown correctly");
    }

    // ── TC_LG_04 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 4,
          description = "TC_LG_04: Empty password should show required validation")
    public void testEmptyPassword() {
        ExtentReportManager.getTest().info("TC_LG_04: Testing login with empty password");

        loginPage.login(ConfigReader.getAdminUsername(), "");

        String validation = loginPage.getValidationMessage();
        ExtentReportManager.getTest().info("Validation message: " + validation);

        Assert.assertTrue(validation.contains("Required"),
                "TC_LG_04 FAILED: Expected 'Required' validation. Got: " + validation);
        ExtentReportManager.getTest().pass("TC_LG_04 PASSED: Empty password validation shown correctly");
    }

    // ── TC_LG_05 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 5,
          description = "TC_LG_05: Wrong username and password should show error")
    public void testInvalidUsernameAndPassword() {
        ExtentReportManager.getTest().info("TC_LG_05: Testing login with wrong username & password");

        loginPage.login("invalidUser", "invalidPass");

        String error = loginPage.getErrorMessage();
        ExtentReportManager.getTest().info("Error message: " + error);

        Assert.assertTrue(error.contains("Invalid credentials"),
                "TC_LG_05 FAILED: Expected error message. Got: " + error);
        ExtentReportManager.getTest().pass("TC_LG_05 PASSED: Invalid credentials rejected correctly");
    }
}
