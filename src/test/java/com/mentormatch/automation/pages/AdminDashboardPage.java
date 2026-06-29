package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for /admin/dashboard
 * Element IDs come from admin-dashboard.component.html.
 */
public class AdminDashboardPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "admin-dashboard-h2-4")
    private WebElement brandHeading;

    @FindBy(id = "admin-dashboard-span-5")
    private WebElement adminBadge;

    @FindBy(id = "admin-dashboard-button-10")
    private WebElement logoutButton;

    public AdminDashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        wait.waitForUrlContains("/admin");
        try {
            wait.waitForVisible(adminBadge);
            return adminBadge.getText().equalsIgnoreCase("Admin");
        } catch (Exception e) {
            return false;
        }
    }

    public String getBrandText() {
        return wait.waitForVisible(brandHeading).getText();
    }

    public void clickLogout() {
        wait.waitForClickable(logoutButton).click();
    }
}
