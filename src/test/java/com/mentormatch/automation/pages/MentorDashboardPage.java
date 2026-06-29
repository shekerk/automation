package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for /mentor/dashboard
 * Element IDs come from mentor-dashboard.component.html.
 */
public class MentorDashboardPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "mentor-dashboard-span-5")
    private WebElement brandName;

    @FindBy(id = "mentor-dashboard-span-6")
    private WebElement brandRoleLabel;

    @FindBy(id = "mentor-dashboard-button-9")
    private WebElement dashboardTab;

    @FindBy(id = "mentor-dashboard-button-13")
    private WebElement sessionRequestsTab;

    @FindBy(id = "mentor-dashboard-button-18")
    private WebElement reviewsTab;

    @FindBy(id = "mentor-dashboard-button-22")
    private WebElement editProfileTab;

    @FindBy(id = "mentor-dashboard-button-26")
    private WebElement notificationsTab;

    @FindBy(id = "mentor-dashboard-button-32")
    private WebElement userPillButton;

    public MentorDashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        try {
            wait.waitForUrlContains("/mentor/dashboard");
            wait.waitForVisible(brandName);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickDashboardTab() {
        wait.waitForClickable(dashboardTab).click();
    }

    public void clickSessionRequestsTab() {
        wait.waitForClickable(sessionRequestsTab).click();
    }

    public void clickReviewsTab() {
        wait.waitForClickable(reviewsTab).click();
    }

    public void clickEditProfileTab() {
        wait.waitForClickable(editProfileTab).click();
    }

    public void clickNotificationsTab() {
        wait.waitForClickable(notificationsTab).click();
    }

    public void clickUserPill() {
        wait.waitForClickable(userPillButton).click();
    }
}
