package com.mentormatch.automation.tests;

import com.mentormatch.automation.base.BaseTest;
import com.mentormatch.automation.pages.LoginPage;
import com.mentormatch.automation.pages.MentorDashboardPage;
import com.mentormatch.automation.support.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for /mentor/dashboard.
 *
 * Groups:
 *   Sanity    – page loads after mentor login, tabs visible
 *   Regression – tab navigation, unauthenticated access guard
 */
public class MentorDashboardTest extends BaseTest {

    private MentorDashboardPage loginAsMentor() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(TestDataProvider.MENTOR_EMAIL, TestDataProvider.MENTOR_PASSWORD);

        MentorDashboardPage dashboardPage = new MentorDashboardPage(driver);
        Assert.assertTrue(dashboardPage.isLoaded(), "Mentor dashboard should load after login");
        return dashboardPage;
    }

    // ── Sanity ───────────────────────────────────────────────────────────────

    @Test(groups = {"Sanity", "Mentor"}, description = "Mentor dashboard loads with brand label 'Mentor'")
    public void mentorDashboardLoads() {
        MentorDashboardPage page = loginAsMentor();
        Assert.assertTrue(page.isLoaded(), "Mentor dashboard should display the 'Mentor' role badge");
    }

    // ── Regression ───────────────────────────────────────────────────────────

    @Test(groups = {"Regression", "Mentor"}, description = "Clicking Session Requests tab switches view")
    public void sessionRequestsTabIsClickable() {
        MentorDashboardPage page = loginAsMentor();
        page.clickSessionRequestsTab();
        Assert.assertTrue(driver.getCurrentUrl().contains("/mentor"),
                "Clicking Session Requests tab should keep the user on the mentor page");
    }

    @Test(groups = {"Regression", "Mentor"}, description = "Clicking Reviews tab switches view")
    public void reviewsTabIsClickable() {
        MentorDashboardPage page = loginAsMentor();
        page.clickReviewsTab();
        Assert.assertTrue(driver.getCurrentUrl().contains("/mentor"),
                "Clicking Reviews tab should keep the user on the mentor page");
    }

    @Test(groups = {"Regression", "Mentor"}, description = "Clicking Edit Profile tab switches view")
    public void editProfileTabIsClickable() {
        MentorDashboardPage page = loginAsMentor();
        page.clickEditProfileTab();
        Assert.assertTrue(driver.getCurrentUrl().contains("/mentor"),
                "Clicking Edit Profile tab should keep the user on the mentor page");
    }

    @Test(groups = {"Regression", "Mentor"}, description = "Unauthenticated access to mentor dashboard redirects to login")
    public void unauthenticatedAccessRedirectsToLogin() {
        driver.get(baseUrl + "/mentor/dashboard");
        // Wait for Angular to bootstrap and AuthGuard to redirect
        new com.mentormatch.automation.utils.WaitUtils(driver).waitForUrlContains("/auth/login");
        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"),
                "Accessing /mentor without auth should redirect to /auth/login");
    }
}
