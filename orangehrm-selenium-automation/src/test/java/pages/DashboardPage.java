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
 * DashboardPage - Page Object for OrangeHRM Dashboard
 *
 * Reached after successful login.
 * Validates navigation menu, widgets, and page elements.
 */
public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ─── LOCATORS ────────────────────────────────────────────────────

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElement dashboardHeader;

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement userDropdown;

    // All nav menu items (Admin, PIM, Leave, Time, Recruitment, etc.)
    @FindBy(xpath = "//ul[@class='oxd-main-menu']/li")
    private List<WebElement> navMenuItems;

    // Dashboard widgets (Time at Work, My Actions, etc.)
    @FindBy(xpath = "//div[@class='oxd-grid-item oxd-grid-item--gutters']")
    private List<WebElement> dashboardWidgets;

    @FindBy(xpath = "//nav[@class='oxd-topbar-body-nav']//a[text()='PIM']")
    private WebElement pimMenuLink;

    @FindBy(xpath = "//nav[@class='oxd-topbar-body-nav']//a[text()='Leave']")
    private WebElement leaveMenuLink;

    @FindBy(xpath = "//span[@class='oxd-userdropdown-tab']")
    private WebElement profileDropdown;

    // ─── CONSTRUCTOR ─────────────────────────────────────────────────

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ─── ACTIONS ─────────────────────────────────────────────────────

    public void navigateToPIM() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenuLink));
        pimMenuLink.click();
    }

    public void navigateToLeave() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveMenuLink));
        leaveMenuLink.click();
    }

    public void clickUserDropdown() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdown));
        userDropdown.click();
    }

    // ─── VERIFICATIONS ───────────────────────────────────────────────

    public boolean isDashboardPageDisplayed() {
        try {
            wait.until(ExpectedConditions.visibilityOf(dashboardHeader));
            return dashboardHeader.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getDashboardHeaderText() {
        wait.until(ExpectedConditions.visibilityOf(dashboardHeader));
        return dashboardHeader.getText();
    }

    public int getNavMenuItemCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(navMenuItems));
        return navMenuItems.size();
    }

    public boolean isUserDropdownVisible() {
        try {
            return userDropdown.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
