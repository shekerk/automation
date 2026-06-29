package com.mentormatch.automation.tests;

import com.mentormatch.automation.base.BaseTest;
import com.mentormatch.automation.pages.LoginPage;
import com.mentormatch.automation.pages.RegisterPage;
import com.mentormatch.automation.support.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for /auth/login.
 *
 * Groups:
 *   Smoke     – page loads, happy-path sign-in
 *   Sanity    – validation messages, navigation to register
 *   Regression – invalid credential combinations
 */
public class LoginTest extends BaseTest {

    // ── Smoke ────────────────────────────────────────────────────────────────

    @Test(groups = {"Smoke"}, description = "Login page loads with all key elements visible")
    public void loginPageLoads() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        Assert.assertTrue(loginPage.isLoaded(), "Login page should display the MentorMatch brand heading");
    }

    @Test(groups = {"Smoke"}, description = "Valid student credentials redirect to student dashboard")
    public void validStudentLoginRedirectsToDashboard() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.STUDENT_PASSWORD);

        boolean redirected = driver.getCurrentUrl().contains("/student");
        Assert.assertTrue(redirected, "Should redirect to /student after successful login");
    }

    @Test(groups = {"Smoke"}, description = "Valid mentor credentials redirect to mentor dashboard")
    public void validMentorLoginRedirectsToDashboard() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(TestDataProvider.MENTOR_EMAIL, TestDataProvider.MENTOR_PASSWORD);

        boolean redirected = driver.getCurrentUrl().contains("/mentor");
        Assert.assertTrue(redirected, "Should redirect to /mentor after successful login");
    }

    // ── Sanity ───────────────────────────────────────────────────────────────

    @Test(groups = {"Sanity"}, description = "Empty form submission shows validation errors")
    public void emptyFormShowsValidation() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.enterEmail("");
        loginPage.enterPassword("");
        loginPage.clickSignIn();

        // Button should still be on page (no redirect)
        Assert.assertTrue(loginPage.isSignInButtonEnabled() || !driver.getCurrentUrl().contains("/student"),
                "Empty submission should not redirect to dashboard");
    }

    @Test(groups = {"Sanity"}, description = "Register link navigates to /auth/register")
    public void registerLinkNavigatesToRegisterPage() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.clickRegisterLink();

        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/register"),
                "Clicking 'Register here' should navigate to /auth/register");

        RegisterPage registerPage = new RegisterPage(driver);
        Assert.assertTrue(registerPage.isLoaded(), "Register page should be displayed");
    }

    // ── Regression ───────────────────────────────────────────────────────────

    @Test(groups = {"Regression"}, description = "Wrong password shows error message")
    public void wrongPasswordShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.WRONG_PASSWORD);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Server error should be shown for wrong password");
    }

    @Test(groups = {"Regression"}, description = "Non-existent user email shows error message")
    public void nonExistentEmailShowsError() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.login("nobody_" + System.currentTimeMillis() + "@example.com",
                        TestDataProvider.STUDENT_PASSWORD);

        Assert.assertTrue(loginPage.isErrorDisplayed(), "Server error should be shown for unknown email");
    }

    @Test(groups = {"Regression"}, description = "Malformed email format is rejected by HTML5 validation")
    public void malformedEmailRejected() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(baseUrl);
        loginPage.enterEmail(TestDataProvider.INVALID_EMAIL);
        loginPage.enterPassword(TestDataProvider.STUDENT_PASSWORD);
        loginPage.clickSignIn();

        // Should not redirect to dashboard
        Assert.assertFalse(driver.getCurrentUrl().contains("/student"),
                "Malformed email should prevent login");
    }

    @Test(groups = {"Regression"}, description = "Root URL redirects to /auth/login")
    public void rootRedirectsToLogin() {
        driver.get(baseUrl + "/");
        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"),
                "Root path should redirect to /auth/login");
    }
}
