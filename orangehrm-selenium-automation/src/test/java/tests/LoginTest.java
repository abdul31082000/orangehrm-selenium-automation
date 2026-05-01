package tests;

import base.BaseClass;
import com.aventstack.extentreports.ExtentTest;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.ConfigReader;
import utils.ExtentReportManager;

/**
 * LoginTest - Test cases for OrangeHRM Login Module
 *
 * Test Scenario: Verify OrangeHRM login functionality
 *    with valid, invalid, and empty credential combinations.
 *
 * Test Cases:
 *  TC_LOGIN_01 - Valid credentials → should reach Dashboard
 *  TC_LOGIN_02 - Invalid password → should show error message
 *  TC_LOGIN_03 - Empty username   → should show Required error
 *  TC_LOGIN_04 - Empty password   → should show Required error
 */
public class LoginTest extends BaseClass {

    private LoginPage loginPage;

    @BeforeMethod
    public void initPage() {
        loginPage = new LoginPage(driver);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LOGIN_01: Valid Login
    // Requirement: User with correct credentials must reach Dashboard
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          groups = {"Smoke", "Regression"},
          description = "TC_LOGIN_01: Verify valid credentials redirect to Dashboard")
    public void tc01_validLoginRedirectsToDashboard() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LOGIN_01 - Valid Login");
        ExtentReportManager.setTest(test);

        test.info("Entering valid username: " + ConfigReader.getValidUsername());
        loginPage.enterUsername(ConfigReader.getValidUsername());

        test.info("Entering valid password");
        loginPage.enterPassword(ConfigReader.getValidPassword());

        test.info("Clicking Login button");
        loginPage.clickLoginButton();

        boolean isDashboardDisplayed = loginPage.isDashboardDisplayed();
        test.info("Dashboard displayed: " + isDashboardDisplayed);

        Assert.assertTrue(isDashboardDisplayed,
            "Dashboard should be visible after valid login");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LOGIN_02: Invalid Password
    // Requirement: Wrong password must show "Invalid credentials" error
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          groups = {"Smoke", "Regression"},
          description = "TC_LOGIN_02: Verify invalid password shows error message")
    public void tc02_invalidPasswordShowsError() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LOGIN_02 - Invalid Password");
        ExtentReportManager.setTest(test);

        test.info("Entering valid username with wrong password");
        loginPage.login(ConfigReader.getValidUsername(), "WrongPassword@123");

        String errorMsg = loginPage.getErrorMessage();
        test.info("Error message displayed: " + errorMsg);

        Assert.assertTrue(errorMsg.contains("Invalid credentials"),
            "Error message should say 'Invalid credentials'");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LOGIN_03: Empty Username
    // Requirement: Submitting with blank username must show Required error
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          groups = {"Regression"},
          description = "TC_LOGIN_03: Verify empty username shows Required validation error")
    public void tc03_emptyUsernameShowsRequiredError() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LOGIN_03 - Empty Username");
        ExtentReportManager.setTest(test);

        test.info("Leaving username empty, entering password only");
        loginPage.enterUsername("");
        loginPage.enterPassword(ConfigReader.getValidPassword());
        loginPage.clickLoginButton();

        boolean isRequiredShown = loginPage.isRequiredErrorDisplayed();
        test.info("Required error shown: " + isRequiredShown);

        Assert.assertTrue(isRequiredShown,
            "'Required' validation error should appear for empty username");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_LOGIN_04: Empty Password
    // Requirement: Submitting with blank password must show Required error
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 4,
          groups = {"Regression"},
          description = "TC_LOGIN_04: Verify empty password shows Required validation error")
    public void tc04_emptyPasswordShowsRequiredError() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_LOGIN_04 - Empty Password");
        ExtentReportManager.setTest(test);

        test.info("Entering username, leaving password empty");
        loginPage.enterUsername(ConfigReader.getValidUsername());
        loginPage.enterPassword("");
        loginPage.clickLoginButton();

        boolean isRequiredShown = loginPage.isRequiredErrorDisplayed();
        test.info("Required error shown: " + isRequiredShown);

        Assert.assertTrue(isRequiredShown,
            "'Required' validation error should appear for empty password");
    }
}
