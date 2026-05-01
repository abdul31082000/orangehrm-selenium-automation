package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * LeavePage - Page Object for Leave Module
 *
 * Test Scenarios:
 *  - Apply for leave
 *  - View leave list
 *  - Cancel leave
 */
public class LeavePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ─── LOCATORS ────────────────────────────────────────────────────

    @FindBy(xpath = "//h5[text()='Apply Leave']")
    private WebElement applyLeaveHeader;

    @FindBy(xpath = "//h5[text()='My Leave List']")
    private WebElement myLeaveListHeader;

    // Leave Type dropdown
    @FindBy(xpath = "(//div[@class='oxd-select-text-input'])[1]")
    private WebElement leaveTypeDropdown;

    // Leave From Date
    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[1]")
    private WebElement fromDateField;

    // Leave To Date
    @FindBy(xpath = "(//input[@placeholder='yyyy-dd-mm'])[2]")
    private WebElement toDateField;

    // Comment field
    @FindBy(xpath = "//textarea[@placeholder='Type Comments here']")
    private WebElement commentField;

    // Apply button
    @FindBy(xpath = "//button[@type='submit']")
    private WebElement applyButton;

    // Success/Info message
    @FindBy(xpath = "//div[@id='oxd-toastr']//p")
    private WebElement toastMessage;

    // Leave list rows
    @FindBy(xpath = "//div[@class='oxd-table-body']//div[@role='row']")
    private List<WebElement> leaveRows;

    // "No Records Found"
    @FindBy(xpath = "//span[text()='No Records Found']")
    private WebElement noRecordsMessage;

    // Sidebar navigation items for Leave module
    @FindBy(xpath = "//a[normalize-space()='Apply']")
    private WebElement applyLeaveLink;

    @FindBy(xpath = "//a[normalize-space()='My Leave']")
    private WebElement myLeaveLink;

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────

    public LeavePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ─── ACTIONS ─────────────────────────────────────────────────────

    public void clickApplyLeaveLink() {
        wait.until(ExpectedConditions.elementToBeClickable(applyLeaveLink));
        applyLeaveLink.click();
    }

    public void clickMyLeaveLink() {
        wait.until(ExpectedConditions.elementToBeClickable(myLeaveLink));
        myLeaveLink.click();
    }

    public void enterFromDate(String date) {
        wait.until(ExpectedConditions.visibilityOf(fromDateField));
        fromDateField.clear();
        fromDateField.sendKeys(date);
    }

    public void enterToDate(String date) {
        toDateField.clear();
        toDateField.sendKeys(date);
    }

    public void enterComment(String comment) {
        wait.until(ExpectedConditions.visibilityOf(commentField));
        commentField.clear();
        commentField.sendKeys(comment);
    }

    public void clickApplyButton() {
        wait.until(ExpectedConditions.elementToBeClickable(applyButton));
        applyButton.click();
    }

    // ─── VERIFICATIONS ───────────────────────────────────────────────

    public boolean isApplyLeavePageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(applyLeaveHeader));
            return applyLeaveHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isMyLeaveListPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(myLeaveListHeader));
            return myLeaveListHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public int getLeaveRowCount() {
        try {
            wait.until(ExpectedConditions.visibilityOfAllElements(leaveRows));
            return leaveRows.size();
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
