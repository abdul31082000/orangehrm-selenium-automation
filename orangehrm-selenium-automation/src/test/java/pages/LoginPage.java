package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * LoginPage - Page Object for OrangeHRM Login Page
 *
 * URL: https://opensource-demo.orangehrmlive.com/web/index.php/auth/login
 *
 * Elements on this page:
 *  - Username input field
 *  - Password input field
 *  - Login button
 *  - Error message label
 */
public class LoginPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ─── LOCATORS (using @FindBy - Page Object Model) ────────────────

    @FindBy(name = "username")
    private WebElement usernameField;

    @FindBy(name = "password")
    private WebElement passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElement loginButton;

    // Error shown when credentials are wrong
    @FindBy(xpath = "//p[contains(@class,'oxd-alert-content-text')]")
    private WebElement errorMessage;

    // Error shown when fields are left empty
    @FindBy(xpath = "//span[text()='Required']")
    private WebElement requiredError;

    // Dashboard header - used to verify successful login
    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        // Initialize @FindBy elements
        PageFactory.initElements(driver, this);
    }

    // ─── ACTIONS ─────────────────────────────────────────────────────

    public void enterUsername(String username) {
        wait.until(ExpectedConditions.visibilityOf(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void enterPassword(String password) {
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    /**
     * Full login action in one step
     */
    public void login(String username, String password) {
        enterUsername(username);
        enterPassword(password);
        clickLoginButton();
    }

    // ─── VERIFICATIONS ───────────────────────────────────────────────

    public boolean isDashboardDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(dashboardHeader));
            return dashboardHeader.isDisplayed();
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

    public boolean isRequiredErrorDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(requiredError));
            return requiredError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }
}
