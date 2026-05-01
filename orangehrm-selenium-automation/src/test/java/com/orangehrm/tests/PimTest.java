package com.orangehrm.tests;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.pages.PimPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 * ============================================================
 * PimTest - Test cases for OrangeHRM PIM (Employee) Module
 * ============================================================
 *
 * REQUIREMENTS:
 *   REQ-PIM-01: Admin can add a new employee with first and last name
 *   REQ-PIM-02: Employee list page must display existing employees
 *   REQ-PIM-03: Search by employee name must return matching results
 *   REQ-PIM-04: Search with invalid name must return no records message
 *   REQ-PIM-05: Add Employee button must be available on employee list
 *
 * TEST CASES:
 * ┌──────────┬────────────────────────────────────────┬──────────────────┬──────────┐
 * │ TC ID    │ Test Case                              │ Expected         │ Type     │
 * ├──────────┼────────────────────────────────────────┼──────────────────┼──────────┤
 * │ TC_PM_01 │ Employee list page loads correctly     │ URL has list     │ Positive │
 * │ TC_PM_02 │ Add new employee with valid data       │ Personal details │ Positive │
 * │ TC_PM_03 │ Search employee by valid name          │ 1+ results shown │ Positive │
 * │ TC_PM_04 │ Search with invalid/random name        │ No Records Found │ Negative │
 * └──────────┴────────────────────────────────────────┴──────────────────┴──────────┘
 */
public class PimTest extends BaseClass {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;
    private PimPage pimPage;

    @BeforeMethod
    public void loginAndGoToPim() {
        loginPage = new LoginPage(driver);
        loginPage.login(ConfigReader.getAdminUsername(), ConfigReader.getAdminPassword());
        dashboardPage = new DashboardPage(driver);
        dashboardPage.clickPimMenu();
        pimPage = new PimPage(driver);
    }

    // ── TC_PM_01 ──────────────────────────────────────────────────────
    @Test(groups = {"smoke", "regression"}, priority = 1,
          description = "TC_PM_01: Employee list page loads correctly")
    public void testEmployeeListPageLoads() {
        ExtentReportManager.getTest().info("TC_PM_01: Verifying employee list page loads");

        boolean loaded = pimPage.isEmployeeListPageLoaded();
        ExtentReportManager.getTest().info("Employee list page loaded: " + loaded);

        Assert.assertTrue(loaded, "TC_PM_01 FAILED: Employee list page did not load");
        ExtentReportManager.getTest().pass("TC_PM_01 PASSED: Employee list page loaded successfully");
    }

    // ── TC_PM_02 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 2,
          description = "TC_PM_02: Add new employee with valid first and last name")
    public void testAddNewEmployee() {
        ExtentReportManager.getTest().info("TC_PM_02: Adding new employee");
        String firstName = ConfigReader.getNewEmpFirstName();
        String lastName  = ConfigReader.getNewEmpLastName();
        ExtentReportManager.getTest().info("Employee: " + firstName + " " + lastName);

        pimPage.addEmployee(firstName, lastName);

        boolean saved = pimPage.isEmployeeSaved();
        ExtentReportManager.getTest().info("Employee saved (personal details page): " + saved);

        Assert.assertTrue(saved,
                "TC_PM_02 FAILED: Employee was not saved. URL: " + driver.getCurrentUrl());
        ExtentReportManager.getTest().pass("TC_PM_02 PASSED: New employee added successfully");
    }

    // ── TC_PM_03 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 3,
          description = "TC_PM_03: Search employee by valid name returns results")
    public void testSearchEmployeeByValidName() {
        ExtentReportManager.getTest().info("TC_PM_03: Searching employee by name 'Admin'");

        pimPage.searchEmployeeByName("Admin");

        int count = pimPage.getEmployeeResultCount();
        ExtentReportManager.getTest().info("Search results count: " + count);

        Assert.assertTrue(count >= 1,
                "TC_PM_03 FAILED: Expected at least 1 result for 'Admin'. Found: " + count);
        ExtentReportManager.getTest().pass("TC_PM_03 PASSED: Search returned " + count + " result(s)");
    }

    // ── TC_PM_04 ──────────────────────────────────────────────────────
    @Test(groups = {"regression"}, priority = 4,
          description = "TC_PM_04: Search with invalid name shows No Records Found")
    public void testSearchEmployeeWithInvalidName() {
        ExtentReportManager.getTest().info("TC_PM_04: Searching with invalid name 'XYZINVALID123'");

        pimPage.searchEmployeeByName("XYZINVALID123");

        boolean noRecord = pimPage.isNoRecordFound();
        ExtentReportManager.getTest().info("No records found message shown: " + noRecord);

        Assert.assertTrue(noRecord,
                "TC_PM_04 FAILED: Expected 'No Records Found' message for invalid search");
        ExtentReportManager.getTest().pass("TC_PM_04 PASSED: No Records Found displayed correctly");
    }
}
