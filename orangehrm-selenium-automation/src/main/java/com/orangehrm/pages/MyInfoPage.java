package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * MyInfoPage - Page Object for the My Info module.
 *
 * Test Scenarios covered:
 *   TS_MYINFO_01 - My Info page loads with user data
 *   TS_MYINFO_02 - Personal Details section visible
 *   TS_MYINFO_03 - Navigate to Change Password section
 */
public class MyInfoPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(name = "firstName")
    private WebElement firstNameField;

    @FindBy(name = "lastName")
    private WebElement lastNameField;

    @FindBy(css = "button[type='submit']")
    private WebElement saveButton;

    @FindBy(css = ".orangehrm-edit-employee-nav-item:last-child")
    private WebElement changePasswordLink;

    // ── Constructor ───────────────────────────────────────────────────
    public MyInfoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ───────────────────────────────────────────────────────
    public void clearAndSetFirstName(String name) {
        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        firstNameField.clear();
        firstNameField.sendKeys(name);
    }

    public void clickSave() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton));
        saveButton.click();
    }

    // ── Verifications ─────────────────────────────────────────────────
    public boolean isMyInfoPageLoaded() {
        try {
            wait.until(ExpectedConditions.urlContains("myInfo"));
            return driver.getCurrentUrl().contains("myInfo");
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFirstNameFieldVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOf(firstNameField));
            return firstNameField.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getFirstNameValue() {
        wait.until(ExpectedConditions.visibilityOf(firstNameField));
        return firstNameField.getAttribute("value");
    }
}
