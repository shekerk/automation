package com.mentormatch.automation.tests;

import com.mentormatch.automation.base.BaseTest;
import com.mentormatch.automation.pages.LoginPage;
import com.mentormatch.automation.pages.RegisterPage;
import com.mentormatch.automation.support.TestDataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Tests for /auth/register.
 *
 * Groups:
 *   Smoke     – page loads, navigation back to login
 *   Sanity    – field-level validation
 *   Regression – duplicate email, short password, missing role
 */
public class RegisterTest extends BaseTest {

    // ── Smoke ────────────────────────────────────────────────────────────────

    @Test(groups = {"Smoke"}, description = "Register page loads and shows the form")
    public void registerPageLoads() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        Assert.assertTrue(registerPage.isLoaded(), "Register page should display MentorMatch heading");
    }

    @Test(groups = {"Smoke"}, description = "Sign In link navigates to /auth/login")
    public void signInLinkNavigatesToLogin() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.clickSignInLink();

        Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"),
                "Clicking 'Sign in' should navigate to login page");

        LoginPage loginPage = new LoginPage(driver);
        Assert.assertTrue(loginPage.isLoaded(), "Login page should be displayed");
    }

    @Test(groups = {"Smoke"}, description = "Successful student registration shows success message")
    public void successfulStudentRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.register(
                TestDataProvider.NEW_STUDENT_NAME,
                TestDataProvider.NEW_STUDENT_EMAIL,
                TestDataProvider.NEW_STUDENT_PASSWORD,
                "STUDENT"
        );

        Assert.assertTrue(registerPage.isSuccessDisplayed(),
                "Success message should appear after valid student registration");
    }

    @Test(groups = {"Smoke"}, description = "Successful mentor registration shows success message")
    public void successfulMentorRegistration() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.register(
                TestDataProvider.NEW_MENTOR_NAME,
                TestDataProvider.NEW_MENTOR_EMAIL,
                TestDataProvider.NEW_MENTOR_PASSWORD,
                "MENTOR"
        );

        Assert.assertTrue(registerPage.isSuccessDisplayed(),
                "Success message should appear after valid mentor registration");
    }

    // ── Sanity ───────────────────────────────────────────────────────────────

    @Test(groups = {"Sanity"}, description = "Empty form submission does not register")
    public void emptyFormDoesNotRegister() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.clickCreateAccount();

        Assert.assertFalse(registerPage.isSuccessDisplayed(),
                "Empty form should not produce a success message");
    }

    @Test(groups = {"Sanity"}, description = "Short name (1 char) triggers validation")
    public void shortNameTriggersValidation() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.enterFullName(TestDataProvider.SHORT_NAME);
        registerPage.enterEmail(TestDataProvider.NEW_STUDENT_EMAIL);
        registerPage.enterPassword(TestDataProvider.NEW_STUDENT_PASSWORD);
        registerPage.selectRole("STUDENT");
        registerPage.clickCreateAccount();

        Assert.assertFalse(registerPage.isSuccessDisplayed(),
                "A 1-character name should not be accepted");
    }

    @Test(groups = {"Sanity"}, description = "Short password (< 6 chars) triggers validation")
    public void shortPasswordTriggersValidation() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.enterFullName(TestDataProvider.NEW_STUDENT_NAME);
        registerPage.enterEmail(TestDataProvider.NEW_STUDENT_EMAIL);
        registerPage.enterPassword(TestDataProvider.SHORT_PASSWORD);
        registerPage.selectRole("STUDENT");
        registerPage.clickCreateAccount();

        Assert.assertFalse(registerPage.isSuccessDisplayed(),
                "A short password should not be accepted");
    }

    // ── Regression ───────────────────────────────────────────────────────────

    @Test(groups = {"Regression"}, description = "Duplicate email shows error message")
    public void duplicateEmailShowsError() {
        // Use a known existing email (student fixture)
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.register(
                "Duplicate User",
                TestDataProvider.STUDENT_EMAIL,
                TestDataProvider.NEW_STUDENT_PASSWORD,
                "STUDENT"
        );

        Assert.assertTrue(registerPage.isErrorDisplayed(),
                "Duplicate email should show an error message");
    }

    @Test(groups = {"Regression"}, description = "Malformed email format shows validation")
    public void malformedEmailShowsValidation() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);
        registerPage.enterFullName(TestDataProvider.NEW_STUDENT_NAME);
        registerPage.enterEmail(TestDataProvider.INVALID_EMAIL);
        registerPage.enterPassword(TestDataProvider.NEW_STUDENT_PASSWORD);
        registerPage.selectRole("STUDENT");
        registerPage.clickCreateAccount();

        Assert.assertFalse(registerPage.isSuccessDisplayed(),
                "Malformed email should not result in successful registration");
    }
}
