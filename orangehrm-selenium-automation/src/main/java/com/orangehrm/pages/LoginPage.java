package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * LoginPage - Page Object for the OrangeHRM Login page.
 * URL: https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
 *
 * Test Scenarios covered:
 *   TS_LOGIN_01 - Valid login
 *   TS_LOGIN_02 - Invalid password
 *   TS_LOGIN_03 - Empty username
 *   TS_LOGIN_04 - Empty password
 *   TS_LOGIN_05 - Both fields empty
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Locators ──────────────────────────────────────────────────────
    @FindBy(name = "username")
    private WebElement usernameInput;

    @FindBy(name = "password")
    private WebElement passwordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement loginButton;

    @FindBy(css = ".oxd-alert-content-text")
    private WebElement errorMessage;

    @FindBy(css = ".oxd-input-field-error-message")
    private WebElement validationMessage;

    @FindBy(css = ".oxd-topbar-header-breadcrumb")
    private WebElement dashboardHeader;

    // ── Constructor ───────────────────────────────────────────────────
    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ───────────────────────────────────────────────────────
    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameInput));
        usernameInput.clear();
        usernameInput.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // ── Verifications ─────────────────────────────────────────────────
    public boolean isDashboardDisplayed() {
        try {
            wait.until(ExpectedConditions.urlContains("dashboard"));
            return driver.getCurrentUrl().contains("dashboard");
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(errorMessage));
            return errorMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public String getValidationMessage() {
        try {
            wait.until(ExpectedConditions.visibilityOf(validationMessage));
            return validationMessage.getText();
        } catch (Exception e) {
            return "";
        }
    }

    public boolean isLoginPageDisplayed() {
        return driver.getCurrentUrl().contains("auth/login");
    }
}
