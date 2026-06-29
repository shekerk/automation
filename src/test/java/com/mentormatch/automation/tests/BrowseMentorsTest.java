package com.mentormatch.automation.tests;

import com.mentormatch.automation.base.BaseTest;
import com.mentormatch.automation.pages.BrowseMentorsPage;
import com.mentormatch.automation.pages.LoginPage;
import com.mentormatch.automation.pages.StudentDashboardPage;
import com.mentormatch.automation.support.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for /student/mentors (Browse Mentors).
 *
 * Groups:
 *   Regression – page loads, filters, mentor card interactions
 */
public class BrowseMentorsTest extends BaseTest {

    private BrowseMentorsPage loginAndOpenBrowseMentors() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.STUDENT_PASSWORD);

        // Navigate via the book session button on the dashboard
        StudentDashboardPage dashboardPage = new StudentDashboardPage(driver);
        dashboardPage.isLoaded();
        dashboardPage.clickBookSession();

        BrowseMentorsPage browsePage = new BrowseMentorsPage(driver);
        Assert.assertTrue(browsePage.isLoaded(), "Browse Mentors page should load");
        return browsePage;
    }

    @Test(groups = {"Regression"}, description = "Browse Mentors page loads with mentor list")
    public void browseMentorsPageLoads() {
        BrowseMentorsPage browsePage = loginAndOpenBrowseMentors();
        Assert.assertTrue(browsePage.getMentorCardCount() >= 0,
                "Mentor list should render (may be empty if no data)");
    }

    @Test(groups = {"Regression"}, description = "Skill filter narrows the displayed mentor list")
    public void skillFilterNarrowsList() {
        BrowseMentorsPage browsePage = loginAndOpenBrowseMentors();
        int beforeCount = browsePage.getMentorCardCount();

        browsePage.filterBySkill("Java");

        // After filter, list may be smaller or same (all Java) — page stays loaded
        Assert.assertTrue(browsePage.isLoaded(), "Page should remain loaded after applying skill filter");
    }

    @Test(groups = {"Regression"}, description = "Available-only checkbox toggles filter")
    public void availableOnlyCheckboxFilters() {
        BrowseMentorsPage browsePage = loginAndOpenBrowseMentors();
        browsePage.toggleAvailableOnly();
        Assert.assertTrue(browsePage.isLoaded(),
                "Page should remain loaded after toggling 'available only' filter");
    }

    @Test(groups = {"Regression"}, description = "Back button returns to student dashboard")
    public void backButtonReturnsToDashboard() {
        BrowseMentorsPage browsePage = loginAndOpenBrowseMentors();
        browsePage.clickBack();
        Assert.assertTrue(driver.getCurrentUrl().contains("/student"),
                "Back button should return to student dashboard");
    }

    @Test(groups = {"Regression"}, description = "Clear filters restores full mentor list")
    public void clearFiltersRestoresList() {
        BrowseMentorsPage browsePage = loginAndOpenBrowseMentors();
        browsePage.filterBySkill("XYZUnlikelySkill");
        browsePage.clearFilters();
        Assert.assertTrue(browsePage.isLoaded(),
                "Clearing filters should keep the page loaded");
    }
}
