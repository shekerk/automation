package com.mentormatch.automation.tests;

import com.mentormatch.automation.base.BaseTest;
import com.mentormatch.automation.pages.BrowseMentorsPage;
import com.mentormatch.automation.pages.LoginPage;
import com.mentormatch.automation.pages.StudentDashboardPage;
import com.mentormatch.automation.support.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for /student/dashboard.
 *
 * Groups:
 *   Sanity    – dashboard loads after login, stats visible
 *   Regression – navigation to sub-pages
 */
public class StudentDashboardTest extends BaseTest {

    /** Logs in as a student and returns the initialised StudentDashboardPage. */
    private StudentDashboardPage loginAsStudent() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.STUDENT_PASSWORD);

        StudentDashboardPage dashboardPage = new StudentDashboardPage(driver);
        Assert.assertTrue(dashboardPage.isLoaded(), "Student dashboard should load after login");
        return dashboardPage;
    }

    // ── Sanity ───────────────────────────────────────────────────────────────

    @Test(groups = {"Sanity"}, description = "Student dashboard loads with stats visible after login")
    public void dashboardLoadsWithStats() {
        StudentDashboardPage dashboard = loginAsStudent();
        Assert.assertTrue(dashboard.areStatsVisible(),
                "All four stat cards should be visible on the student dashboard");
    }

    @Test(groups = {"Sanity"}, description = "'Book session' button is visible on the dashboard")
    public void bookSessionButtonIsVisible() {
        StudentDashboardPage dashboard = loginAsStudent();
        // If isLoaded() passes (which requires bookSessionButton to be visible), the button exists.
        Assert.assertTrue(dashboard.isLoaded(), "'Book session' button should be visible");
    }

    // ── Regression ───────────────────────────────────────────────────────────

    @Test(groups = {"Regression"}, description = "Clicking 'Book session' navigates to browse-mentors page")
    public void bookSessionNavigatesToBrowseMentors() {
        StudentDashboardPage dashboard = loginAsStudent();
        dashboard.clickBookSession();

        BrowseMentorsPage browsePage = new BrowseMentorsPage(driver);
        Assert.assertTrue(browsePage.isLoaded(),
                "Clicking 'Book session' should open the Browse Mentors page");
    }

    @Test(groups = {"Regression"}, description = "Unauthenticated access to dashboard redirects to login")
    public void unauthenticatedAccessRedirectsToLogin() {
        driver.get(baseUrl + "/student/dashboard");
        new com.mentormatch.automation.utils.WaitUtils(driver).waitForUrlContains("/auth/login");
        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"),
                "Accessing /student/dashboard without auth should redirect to /auth/login");
    }

    @Test(groups = {"Regression"}, description = "Edit profile button navigates to /student/profile")
    public void editProfileNavigatesToProfile() {
        StudentDashboardPage dashboard = loginAsStudent();
        dashboard.clickEditProfile();
        Assert.assertTrue(driver.getCurrentUrl().contains("/student/profile"),
                "Clicking 'Edit profile' should navigate to /student/profile");
    }
}
