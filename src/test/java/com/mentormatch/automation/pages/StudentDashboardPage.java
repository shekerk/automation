package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

/**
 * Page Object for /student/dashboard
 * Element IDs come from student-dashboard.component.html.
 */
public class StudentDashboardPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "dashboard-book-btn")
    private WebElement bookSessionButton;

    @FindBy(id = "stat-total-sessions")
    private WebElement statTotalSessions;

    @FindBy(id = "stat-upcoming")
    private WebElement statUpcoming;

    @FindBy(id = "stat-pending")
    private WebElement statPending;

    @FindBy(id = "stat-completed")
    private WebElement statCompleted;

    @FindBy(id = "student-dashboard-button-58")
    private WebElement editProfileButton;

    @FindBy(id = "student-dashboard-button-33")
    private WebElement viewAllSessionsButton;

    public StudentDashboardPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        wait.waitForUrlContains("/student");
        try {
            wait.waitForVisible(bookSessionButton);
            return bookSessionButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void clickBookSession() {
        wait.waitForClickable(bookSessionButton).click();
    }

    public boolean areStatsVisible() {
        try {
            wait.waitForVisible(statTotalSessions);
            wait.waitForVisible(statUpcoming);
            wait.waitForVisible(statPending);
            wait.waitForVisible(statCompleted);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickEditProfile() {
        wait.waitForClickable(editProfileButton).click();
    }

    public void clickViewAllSessions() {
        wait.waitForClickable(viewAllSessionsButton).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
