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
import pages.LoginPage;
import pages.PIMPage;
import utils.ConfigReader;
import utils.ExtentReportManager;

import java.time.Duration;

/**
 * PIMTest - Test cases for PIM (Employee Management) Module
 *
 * Test Scenario: Verify employee management CRUD operations
 *    work correctly in OrangeHRM PIM module.
 *
 * Test Cases:
 *  TC_PIM_01 - Add new employee → Employee Info page loads
 *  TC_PIM_02 - Search existing employee → appears in results
 *  TC_PIM_03 - Search with invalid name → No Records Found
 *  TC_PIM_04 - Employee list loads with rows
 *  TC_PIM_05 - Add Employee button navigates to Add Employee page
 */
public class PIMTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PIMPage pimPage;

    @BeforeMethod
    public void loginAndGoToPIM() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getValidUsername(), ConfigReader.getValidPassword());

        dashboardPage = new DashboardPage(driver);
        dashboardPage.navigateToPIM();

        pimPage = new PIMPage(driver);
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_PIM_01: Add New Employee
    // Requirement: Adding an employee should navigate to Employee Info page
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 1,
          groups = {"Regression"},
          description = "TC_PIM_01: Add new employee and verify Employee Info page loads")
    public void tc01_addNewEmployee() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_PIM_01 - Add New Employee");
        ExtentReportManager.setTest(test);

        test.info("Clicking Add Employee button");
        pimPage.clickAddEmployee();

        Assert.assertTrue(pimPage.isAddEmployeePageDisplayed(),
            "Add Employee page should be displayed");
        test.info("Add Employee page is displayed");

        test.info("Entering employee details: TestAuto LastAuto");
        pimPage.enterFirstName("TestAuto");
        pimPage.enterLastName("LastAuto");

        test.info("Clicking Save");
        pimPage.clickSave();

        // After save, Employee Info page should appear
        boolean isInfoPageDisplayed = pimPage.isEmployeeInfoPageDisplayed();
        test.info("Employee Info page displayed: " + isInfoPageDisplayed);

        Assert.assertTrue(isInfoPageDisplayed,
            "Employee Information page should load after saving new employee");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_PIM_02: Search Existing Employee
    // Requirement: Searching "Admin" should return at least 1 result
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 2,
          groups = {"Smoke", "Regression"},
          description = "TC_PIM_02: Search for existing employee returns results")
    public void tc02_searchExistingEmployee() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_PIM_02 - Search Existing Employee");
        ExtentReportManager.setTest(test);

        test.info("Searching for employee: Admin");
        pimPage.searchEmployee("Admin");

        int rowCount = pimPage.getEmployeeRowCount();
        test.info("Search results found: " + rowCount);

        Assert.assertTrue(rowCount >= 1,
            "At least 1 employee should be found for search term 'Admin'");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_PIM_03: Search Non-Existent Employee (Negative Test)
    // Requirement: Searching a name that doesn't exist → No Records Found
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 3,
          groups = {"Regression"},
          description = "TC_PIM_03: Search non-existent employee shows No Records Found")
    public void tc03_searchNonExistentEmployee() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_PIM_03 - Search Non-Existent Employee (Negative)");
        ExtentReportManager.setTest(test);

        test.info("Searching for employee that does not exist: XYZABC999");
        pimPage.searchEmployee("XYZABC999");

        boolean isNoRecords = pimPage.isNoRecordsFoundDisplayed();
        test.info("No Records Found displayed: " + isNoRecords);

        Assert.assertTrue(isNoRecords,
            "'No Records Found' message should appear for non-existent employee");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_PIM_04: Employee List Loads With Records
    // Requirement: PIM employee list should have at least 1 employee row
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 4,
          groups = {"Smoke", "Regression"},
          description = "TC_PIM_04: Employee list shows existing records")
    public void tc04_employeeListHasRecords() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_PIM_04 - Employee List Has Records");
        ExtentReportManager.setTest(test);

        // Wait for default list to load
        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        int rowCount = pimPage.getEmployeeRowCount();
        test.info("Employee rows in list: " + rowCount);

        Assert.assertTrue(rowCount >= 1,
            "Employee list should have at least 1 record loaded");
    }

    // ─────────────────────────────────────────────────────────────────
    // TC_PIM_05: Add Employee Button Navigation
    // Requirement: Clicking Add Employee must go to Add Employee page
    // ─────────────────────────────────────────────────────────────────
    @Test(priority = 5,
          groups = {"Regression"},
          description = "TC_PIM_05: Add Employee button navigates to Add Employee page")
    public void tc05_addEmployeeButtonNavigation() {
        ExtentTest test = ExtentReportManager.getInstance()
            .createTest("TC_PIM_05 - Add Employee Button Navigation");
        ExtentReportManager.setTest(test);

        test.info("Clicking Add Employee button");
        pimPage.clickAddEmployee();

        boolean isAddPageVisible = pimPage.isAddEmployeePageDisplayed();
        test.info("Add Employee page visible: " + isAddPageVisible);

        Assert.assertTrue(isAddPageVisible,
            "Clicking Add Employee button should navigate to the Add Employee form");
    }
}
