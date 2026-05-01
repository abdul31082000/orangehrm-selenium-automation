package com.orangehrm.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * DashboardPage - Page Object for OrangeHRM Dashboard.
 *
 * Test Scenarios covered:
 *   TS_DASH_01 - Dashboard loads after login
 *   TS_DASH_02 - All main menu items are visible
 *   TS_DASH_03 - User can navigate to PIM module
 *   TS_DASH_04 - Logout works correctly
 */
public class DashboardPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // ── Locators ──────────────────────────────────────────────────────
    @FindBy(css = ".oxd-topbar-header-breadcrumb h6")
    private WebElement dashboardTitle;

    @FindBy(css = ".oxd-main-menu-item")
    private List<WebElement> menuItems;

    @FindBy(linkText = "PIM")
    private WebElement pimMenuLink;

    @FindBy(linkText = "Leave")
    private WebElement leaveMenuLink;

    @FindBy(linkText = "My Info")
    private WebElement myInfoMenuLink;

    @FindBy(css = ".oxd-userdropdown-tab")
    private WebElement userDropdown;

    @FindBy(css = ".oxd-userdropdown-link:last-child")
    private WebElement logoutLink;

    // ── Constructor ───────────────────────────────────────────────────
    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        PageFactory.initElements(driver, this);
    }

    // ── Actions ───────────────────────────────────────────────────────
    public void clickPimMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(pimMenuLink));
        pimMenuLink.click();
    }

    public void clickLeaveMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(leaveMenuLink));
        leaveMenuLink.click();
    }

    public void clickMyInfoMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(myInfoMenuLink));
        myInfoMenuLink.click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(userDropdown));
        userDropdown.click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink));
        logoutLink.click();
    }

    // ── Verifications ─────────────────────────────────────────────────
    public boolean isDashboardLoaded() {
        try {
            wait.until(ExpectedConditions.visibilityOf(dashboardTitle));
            return dashboardTitle.getText().equalsIgnoreCase("Dashboard");
        } catch (Exception e) {
            return false;
        }
    }

    public int getMenuItemCount() {
        wait.until(ExpectedConditions.visibilityOfAllElements(menuItems));
        return menuItems.size();
    }

    public boolean isMenuItemVisible(String menuName) {
        return menuItems.stream()
                .anyMatch(m -> m.getText().trim().equalsIgnoreCase(menuName));
    }

    public boolean isLoginPageAfterLogout() {
        try {
            wait.until(ExpectedConditions.urlContains("auth/login"));
            return driver.getCurrentUrl().contains("auth/login");
        } catch (Exception e) {
            return false;
        }
    }
}
