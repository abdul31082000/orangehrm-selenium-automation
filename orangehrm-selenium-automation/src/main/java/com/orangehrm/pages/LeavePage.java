package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * LeavePage - Page Object for the Leave module.
 *
 * Test Scenarios covered:
 *   TS_LEAVE_01 - Apply Leave page loads correctly
 *   TS_LEAVE_02 - Leave list page displays records
 *   TS_LEAVE_03 - Apply leave with missing fields shows validation
 */
public class LeavePage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = ".oxd-topbar-body-nav-tab:nth-child(3)")
    private WebElement applyLeaveTab;

    @FindBy(css = ".oxd-topbar-body-nav-tab:nth-child(1)")
    private WebElement leaveListTab;

    @FindBy(css = "button[type='submit']")
    private WebElement applyButton;

    // ── Constructor ───────────────────────────────────────────────────
    public LeavePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ───────────────────────────────────────────────────────
    public void clickApplyLeaveTab() {
        wait.until(ExpectedConditions.elementToBeClickable(applyLeaveTab));
        applyLeaveTab.click();
    }

    public void clickLeaveListTab() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveListTab));
        leaveListTab.click();
    }

    public void clickApplyWithoutFilling() {
        wait.until(ExpectedConditions.elementToBeClickable(applyButton));
        applyButton.click();
    }

    // ── Verifications ─────────────────────────────────────────────────
    public boolean isApplyLeavePageLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("applyLeave"));
            return driver.getCurrentUrl().contains("applyLeave");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLeaveListPageLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("viewLeaveList"));
            return driver.getCurrentUrl().contains("viewLeaveList");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isLeaveModuleLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("leave"));
            return driver.getCurrentUrl().contains("leave");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isValidationErrorShown() {
        try {
            WebElement error = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.cssSelector(".oxd-input-field-error-message")));
            return error.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
