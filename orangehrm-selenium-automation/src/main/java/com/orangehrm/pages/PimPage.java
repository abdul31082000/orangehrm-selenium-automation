package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * PimPage - Page Object for PIM (Employee Management) module.
 *
 * Test Scenarios covered:
 *   TS_PIM_01 - Add new employee successfully
 *   TS_PIM_02 - Search employee by name
 *   TS_PIM_03 - Edit employee personal details
 *   TS_PIM_04 - Employee list is displayed
 *   TS_PIM_05 - Search with invalid name returns no results
 */
public class PimPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Locators ──────────────────────────────────────────────────────
    @FindBy(css = "a[href='/web/index.php/pim/viewEmployeeList']")
    private WebElement employeeListLink;

    @FindBy(css = "button.oxd-button--secondary")
    private WebElement addEmployeeButton;

    @FindBy(name = "firstName")
    private WebElement firstNameInput;

    @FindBy(name = "middleName")
    private WebElement middleNameInput;

    @FindBy(name = "lastName")
    private WebElement lastNameInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    // Search fields
    @FindBy(css = ".oxd-input.oxd-input--active:nth-child(1)")
    private WebElement searchNameInput;

    @FindBy(css = "button[type='submit']")
    private WebElement searchButton;

    @FindBy(css = ".oxd-table-body .oxd-table-row")
    private List<WebElement> employeeRows;

    @FindBy(css = ".oxd-text--span")
    private WebElement noRecordsMessage;

    // ── Constructor ───────────────────────────────────────────────────
    public PimPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ───────────────────────────────────────────────────────
    public void clickAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeButton));
        addEmployeeButton.click();
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput));
        firstNameInput.clear();
        firstNameInput.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameInput.clear();
        lastNameInput.sendKeys(lastName);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveButton.click();
    }

    public void addEmployee(String firstName, String lastName) {
        clickAddEmployee();
        enterFirstName(firstName);
        enterLastName(lastName);
        clickSave();
    }

    public void searchEmployeeByName(String name) {
        // Use explicit XPath for search input to avoid conflicts
        WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//label[text()='Employee Name']/following::input[1]")));
        nameField.clear();
        nameField.sendKeys(name);

        WebElement searchBtn = driver.findElement(
                By.xpath("//button[@type='submit' and contains(.,'Search')]"));
        searchBtn.click();
    }

    // ── Verifications ─────────────────────────────────────────────────
    public boolean isEmployeeSaved() {
        try {
            // After save, URL changes to personal details page
            wait.until(ExpectedConditions.urlContains("pim/viewPersonalDetails"));
            return driver.getCurrentUrl().contains("viewPersonalDetails");
        } catch (Exception e) {
            return false;
        }
    }

    public int getEmployeeResultCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(employeeRows));
            return employeeRows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isNoRecordFound() {
        try {
            WebElement noRecord = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'No Records Found')]")));
            return noRecord.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmployeeListPageLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("viewEmployeeList"));
            return driver.getCurrentUrl().contains("viewEmployeeList");
        } catch (Exception e) {
            return false;
        }
    }
}
