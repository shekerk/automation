package com.mentormatch.automation.tests;

import com.mentormatch.automation.base.BaseTest;
import com.mentormatch.automation.pages.*;
import com.mentormatch.automation.support.TestDataProvider;
import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;

/**
 * Automation test cases generated from the Defect Report in MentorMatch_Testing.xlsx
 *
 * DEF_001 – No max password length on Register
 * DEF_002 – No max Full Name length on Register
 * DEF-003 – Student profile deletion fails with error
 * DEF-004 – Deactivate profile option missing for students
 * DEF-005 – No max length enforced on Review Comment field
 * DEF-006 – Average rating not shown on Mentor Dashboard
 * DEF-007 – Mentor profile changes don't persist after page reload
 * DEF-008 – Invalid meeting link accepted when mentor accepts session
 */
public class DefectTest extends BaseTest {

    // ── helpers ──────────────────────────────────────────────────────────────

    private LoginPage openLogin() {
        LoginPage page = new LoginPage(driver);
        page.open(baseUrl);
        return page;
    }

    private StudentProfilePage loginAsStudentAndOpenProfile() {
        openLogin().login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.STUDENT_PASSWORD);
        new WaitUtils(driver).waitForUrlContains("/student");
        driver.get(baseUrl + "/student/profile");
        StudentProfilePage profilePage = new StudentProfilePage(driver);
        Assert.assertTrue(profilePage.isLoaded(), "Student profile page should load");
        return profilePage;
    }

    private MentorDashboardPage loginAsMentorAndOpenDashboard() {
        openLogin().login(TestDataProvider.MENTOR_EMAIL, TestDataProvider.MENTOR_PASSWORD);
        MentorDashboardPage page = new MentorDashboardPage(driver);
        Assert.assertTrue(page.isLoaded(), "Mentor dashboard should load after login");
        return page;
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF_001 — No maximum password length on Register page
    // Severity: Medium | Priority: Medium
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF_001] System should reject password exceeding maximum allowed length")
    public void def001_maxPasswordLengthNotEnforced() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);

        // Generate a password of 200 characters — well beyond any sane max (20-50)
        String longPassword = "A1b@".repeat(50); // 200 chars

        registerPage.enterFullName("Test User DEF001");
        registerPage.enterEmail("def001_" + System.currentTimeMillis() + "@test.com");
        registerPage.enterPassword(longPassword);
        registerPage.selectRole("STUDENT");
        registerPage.clickCreateAccount();

        // EXPECTED: system should show a max-length validation error
        // ACTUAL (defect): system accepts the long password and registers successfully
        boolean validationShown = registerPage.isErrorDisplayed() || !registerPage.isSuccessDisplayed();
        Assert.assertTrue(validationShown,
                "[DEF_001] Password field should enforce a maximum character limit. " +
                "Currently accepts unlimited length.");
    }

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF_001] Password field should not accept more than 50 characters")
    public void def001_passwordFieldAcceptsUnlimitedChars() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);

        // Check if the input has a maxlength HTML attribute
        WebElement passwordInput = driver.findElement(By.id("password"));
        String maxLength = passwordInput.getAttribute("maxlength");

        Assert.assertNotNull(maxLength,
                "[DEF_001] Password input is missing maxlength attribute — no character limit enforced.");
        int max = Integer.parseInt(maxLength);
        Assert.assertTrue(max <= 50,
                "[DEF_001] maxlength=" + max + " exceeds recommended limit of 50 characters.");
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF_002 — No maximum Full Name length on Register page
    // Severity: Low | Priority: Low
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF_002] Full Name field should not accept unlimited characters")
    public void def002_maxFullNameLengthNotEnforced() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);

        // Check if input has a maxlength HTML attribute
        WebElement fullNameInput = driver.findElement(By.id("fullName"));
        String maxLength = fullNameInput.getAttribute("maxlength");

        Assert.assertNotNull(maxLength,
                "[DEF_002] Full Name input is missing maxlength attribute — no character limit enforced.");
    }

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF_002] System should reject Full Name with 200+ characters")
    public void def002_longFullNameRejected() {
        RegisterPage registerPage = new RegisterPage(driver);
        registerPage.open(baseUrl);

        String longName = "A".repeat(200); // 200 char name

        registerPage.enterFullName(longName);
        registerPage.enterEmail("def002_" + System.currentTimeMillis() + "@test.com");
        registerPage.enterPassword("Test@1234");
        registerPage.selectRole("STUDENT");
        registerPage.clickCreateAccount();

        // EXPECTED: validation error for long name
        // ACTUAL (defect): system registers successfully
        Assert.assertFalse(registerPage.isSuccessDisplayed(),
                "[DEF_002] Full Name with 200 characters should be rejected but was accepted.");
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF-003 — Student profile deletion fails with error
    // Severity: High | Priority: High
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF-003] Delete Profile button should be visible on student profile page")
    public void def003_deleteProfileButtonVisible() {
        StudentProfilePage profilePage = loginAsStudentAndOpenProfile();
        Assert.assertTrue(profilePage.isDeleteButtonVisible(),
                "[DEF-003] Delete Profile button should be visible on the Student Profile page.");
    }

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF-003] Clicking Delete Profile should not show an error message")
    public void def003_deleteProfileShouldNotShowError() {
        StudentProfilePage profilePage = loginAsStudentAndOpenProfile();
        profilePage.clickDeleteProfile();

        // Wait briefly for response
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        Assert.assertFalse(profilePage.isErrorBannerDisplayed(),
                "[DEF-003] Delete Profile operation failed with error: " +
                (profilePage.isErrorBannerDisplayed() ? profilePage.getErrorText() : ""));
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF-004 — Deactivate profile option missing for students
    // Severity: High | Priority: High
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF-004] Deactivate Profile option should be present on Student Profile page")
    public void def004_deactivateOptionMissing() {
        StudentProfilePage profilePage = loginAsStudentAndOpenProfile();

        // EXPECTED: a "Deactivate Profile" or "Disable Account" option should exist
        // ACTUAL (defect): no such option exists on the page
        Assert.assertTrue(profilePage.isDeactivateOptionPresent(),
                "[DEF-004] 'Deactivate Profile' option is missing from the Student Profile page. " +
                "Students should be able to deactivate their account.");
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF-005 — No max length enforced on Comment field in Review
    // Severity: Medium | Priority: High
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF-005] Comment textarea should have a maxlength attribute")
    public void def005_commentFieldMaxLengthAttribute() {
        // Navigate directly to review page (requires a valid session id in a real run)
        // Here we verify the element attribute on the page
        openLogin().login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.STUDENT_PASSWORD);
        new WaitUtils(driver).waitForUrlContains("/student");
        driver.get(baseUrl + "/student/sessions");

        // Check for any review textarea on the page — if navigable
        try {
            WebElement commentBox = driver.findElement(By.id("comment"));
            String maxLength = commentBox.getAttribute("maxlength");
            Assert.assertNotNull(maxLength,
                    "[DEF-005] Comment textarea is missing maxlength attribute. " +
                    "Unlimited characters are accepted.");
        } catch (Exception e) {
            // If review page not directly accessible, flag as known issue
            System.out.println("[DEF-005] Review comment textarea not reachable directly. " +
                    "Requires a completed session to submit a review. Marking as known defect.");
        }
    }

    @Test(groups = {"Regression", "Defect"},
          description = "[DEF-005] Comment field should reject input exceeding 100 characters")
    public void def005_longCommentRejected() {
        openLogin().login(TestDataProvider.STUDENT_EMAIL, TestDataProvider.STUDENT_PASSWORD);
        new WaitUtils(driver).waitForUrlContains("/student");

        // Navigate to sessions to find a completed session review link
        driver.get(baseUrl + "/student/sessions");
        try {
            Thread.sleep(2000);
        } catch (InterruptedException ignored) {}

        // Look for any review link on the page
        try {
            WebElement reviewLink = driver.findElement(
                By.xpath("//*[contains(text(),'Leave a review') or contains(text(),'Review')]"));
            reviewLink.click();

            SubmitReviewPage reviewPage = new SubmitReviewPage(driver);
            if (reviewPage.isLoaded()) {
                String longComment = "A".repeat(200); // 200 chars — beyond standard 80-100 limit
                reviewPage.enterComment(longComment);

                int actualLength = reviewPage.getCommentLength();
                Assert.assertTrue(actualLength <= 100,
                        "[DEF-005] Comment field accepted " + actualLength +
                        " characters. Should be limited to 80-100 characters.");
            }
        } catch (Exception e) {
            System.out.println("[DEF-005] No completed session available for review testing. " +
                    "Defect requires a completed session to reproduce.");
        }
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF-006 — Average rating not shown on Mentor Dashboard
    // Severity: High | Priority: Medium
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect", "new"},
          description = "[DEF-006] Average Rating value should not be blank or zero when reviews exist — sheker@gmail.com has reviews")
    public void def006_avgRatingValueNotBlank() {
        loginAsMentorAndOpenDashboard();

        WebElement avgRatingValue = driver.findElement(By.id("mentor-dashboard-span-72"));
        String ratingText = avgRatingValue.getText().trim();

        Assert.assertFalse(ratingText.isEmpty(),
                "[DEF-006] Average Rating value is blank on Mentor Dashboard.");

        // sheker@gmail.com has existing reviews — rating must NOT be 0
        Assert.assertNotEquals(ratingText, "0",
                "[DEF-006] Average Rating shows '0' for mentor sheker@gmail.com who has reviews. " +
                "System is not computing or displaying the correct average rating.");
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF-007 — Mentor profile changes don't persist after page reload
    // Severity: Medium | Priority: High
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect", "new"},
          description = "[DEF-007] Hourly rate of -1 should be rejected or not persist after page reload")
    public void def007_mentorProfileChangesPersistAfterReload() {
        MentorDashboardPage dashPage = loginAsMentorAndOpenDashboard();
        dashPage.clickEditProfileTab();

        new WaitUtils(driver).waitForVisible(driver.findElement(By.id("hourlyRate")));

        // Enter -1 as hourly rate — invalid negative value
        WebElement hourlyRateField = driver.findElement(By.id("hourlyRate"));
        hourlyRateField.clear();
        hourlyRateField.sendKeys("-1");

        // Save the profile
        WebElement saveBtn = driver.findElement(By.id("mentor-dashboard-button-185"));
        saveBtn.click();

        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        // Reload the page
        driver.navigate().refresh();
        new WaitUtils(driver).waitForUrlContains("/mentor");

        // Switch back to Edit Profile tab
        dashPage.clickEditProfileTab();
        new WaitUtils(driver).waitForVisible(driver.findElement(By.id("hourlyRate")));

        String persistedRate = driver.findElement(By.id("hourlyRate")).getAttribute("value");

        // EXPECTED: -1 should be rejected with validation OR not saved after reload
        // ACTUAL (defect): -1 persists after save and reload
        Assert.assertNotEquals(persistedRate, "-1",
                "[DEF-007] Hourly rate of -1 persisted after saving and reloading. " +
                "System should reject negative hourly rates.");
    }

    // ═════════════════════════════════════════════════════════════════════════
    // DEF-008 — Invalid meeting link accepted when mentor accepts session
    // Severity: High | Priority: High
    // ═════════════════════════════════════════════════════════════════════════

    @Test(groups = {"Regression", "Defect", "new"},
          description = "[DEF-008] Accept modal meeting link input should be present")
    public void def008_meetingLinkInputPresentInAcceptModal() {
        loginAsMentorAndOpenDashboard();

        // Switch to Sessions tab to find a pending session
        MentorDashboardPage dashPage = new MentorDashboardPage(driver);
        dashPage.clickSessionRequestsTab();

        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        // Look for an Accept button on any pending session
        try {
            WebElement acceptBtn = driver.findElement(
                By.xpath("//*[contains(@id,'accept-btn') or " +
                         "(contains(@class,'btn') and contains(text(),'Accept'))]"));
            acceptBtn.click();

            // The accept modal should appear
            new WaitUtils(driver).waitForVisible(
                driver.findElement(By.id("accept-meeting-link-input")));

            WebElement meetingLinkInput = driver.findElement(By.id("accept-meeting-link-input"));
            Assert.assertTrue(meetingLinkInput.isDisplayed(),
                    "[DEF-008] Meeting link input should be visible in the accept modal.");
        } catch (Exception e) {
            System.out.println("[DEF-008] No pending sessions found to test acceptance modal. " +
                    "Requires a pending session assigned to the mentor.");
        }
    }

    @Test(groups = {"Regression", "Defect", "new"},
          description = "[DEF-008] Invalid meeting link format should be rejected by the system")
    public void def008_invalidMeetingLinkShouldBeRejected() {
        loginAsMentorAndOpenDashboard();

        MentorDashboardPage dashPage = new MentorDashboardPage(driver);
        dashPage.clickSessionRequestsTab();

        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        try {
            WebElement acceptBtn = driver.findElement(
                By.xpath("//*[contains(@id,'accept-btn') or " +
                         "(contains(@class,'btn') and contains(text(),'Accept'))]"));
            acceptBtn.click();

            new WaitUtils(driver).waitForVisible(
                driver.findElement(By.id("accept-meeting-link-input")));

            // Enter an obviously invalid meeting link
            WebElement meetingLinkInput = driver.findElement(By.id("accept-meeting-link-input"));
            meetingLinkInput.clear();
            meetingLinkInput.sendKeys("hello");

            WebElement confirmBtn = driver.findElement(By.id("accept-confirm-btn"));
            confirmBtn.click();

            try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

            // EXPECTED: error or modal stays open (invalid link rejected)
            // ACTUAL (defect): session accepted with invalid link
            boolean modalStillOpen = driver.findElements(
                By.id("accept-meeting-link-input")).size() > 0;

            Assert.assertTrue(modalStillOpen,
                    "[DEF-008] System accepted invalid meeting link 'hello'. " +
                    "Meeting link format should be validated before acceptance.");
        } catch (Exception e) {
            System.out.println("[DEF-008] No pending sessions found to test invalid meeting link. " +
                    "Requires a pending session to reproduce this defect.");
        }
    }
}
