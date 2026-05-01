package pages;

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
 * PIMPage - Page Object for PIM (Employee Management) Module
 *
 * Test Scenarios:
 *  - Add a new employee
 *  - Search employee by name
 *  - Verify employee appears in list
 *  - Delete employee
 *  - Search with invalid name (negative)
 */
public class PIMPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ─── LOCATORS ────────────────────────────────────────────────────

    // Add Employee button
    @FindBy(xpath = "//button[normalize-space()='Add Employee']")
    private WebElement addEmployeeButton;

    // Add Employee Form fields
    @FindBy(xpath = "//input[@placeholder='First Name']")
    private WebElement firstNameField;

    @FindBy(xpath = "//input[@placeholder='Middle Name']")
    private WebElement middleNameField;

    @FindBy(xpath = "//input[@placeholder='Last Name']")
    private WebElement lastNameField;

    // Save button in Add Employee form
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement saveButton;

    // Search section - Employee Name field
    @FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
    private WebElement searchNameField;

    // Search button
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement searchButton;

    // "No Records Found" message
    @FindBy(xpath = "//span[text()='No Records Found']")
    private WebElement noRecordsMessage;

    // Employee list rows
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@role='row']")
    private List<WebElement> employeeRows;

    // Success toast message
    @FindBy(xpath = "//div[@id='oxd-toastr']//p")
    private WebElement toastMessage;

    // Page header
    @FindBy(xpath = "//h5[text()='Employee Information']")
    private WebElement employeeInfoHeader;

    @FindBy(xpath = "//h6[text()='Add Employee']")
    private WebElement addEmployeeHeader;

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────

    public PIMPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ─── ACTIONS ─────────────────────────────────────────────────────

    public void clickAddEmployee() {
        wait.until(ExpectedConditions.elementToBeClickable(addEmployeeButton));
        addEmployeeButton.click();
    }

    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        firstNameField.clear();
        firstNameField.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lastNameField.clear();
        lastNameField.sendKeys(lastName);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveButton.click();
    }

    /**
     * Add a new employee in one step
     */
    public void addEmployee(String firstName, String lastName) {
        clickAddEmployee();
        enterFirstName(firstName);
        enterLastName(lastName);
        clickSave();
    }

    public void searchEmployee(String name) {
        wait.until(ExpectedConditions.visibilityOf(searchNameField));
        searchNameField.clear();
        searchNameField.sendKeys(name);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton));
        searchButton.click();

        // Wait for results to load
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void deleteFirstEmployeeInList() {
        wait.until(ExpectedConditions.visibilityOfAllElements(employeeRows));
        // Click the delete icon in the first row
        WebElement deleteButton = employeeRows.get(0)
            .findElement(By.xpath(".//button[contains(@class,'delete')]//i[contains(@class,'bi-trash')]//.."));
        deleteButton.click();

        // Confirm delete in popup
        WebElement confirmButton = driver.findElement(
            By.xpath("//button[normalize-space()='Yes, Delete']")
        );
        wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
        confirmButton.click();
    }

    // ─── VERIFICATIONS ───────────────────────────────────────────────

    public boolean isAddEmployeePageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(addEmployeeHeader));
            return addEmployeeHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isEmployeeInfoPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(employeeInfoHeader));
            return employeeInfoHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getEmployeeRowCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(employeeRows));
            return employeeRows.size();
        } catch (Exception e) {
            return 0;
        }
    }

    public boolean isNoRecordsFoundDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(noRecordsMessage));
            return noRecordsMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getToastMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(toastMessage));
            return toastMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }
}
