package com.mentormatch.automation.support;

/**
 * Central store for test credential and data constants.
 * Sensitive values (passwords etc.) should be passed via environment variables in CI.
 * Override at runtime: -DstudentEmail=... -DstudentPassword=...
 */
public class TestDataProvider {

    // ── Student credentials ──────────────────────────────────────────────────
    public static final String STUDENT_EMAIL    = prop("studentEmail",    "student@test.com");
    public static final String STUDENT_PASSWORD = prop("studentPassword", "Test@1234");

    // ── Mentor credentials ───────────────────────────────────────────────────
    public static final String MENTOR_EMAIL    = prop("mentorEmail",    "sheker@gmail.com");
    public static final String MENTOR_PASSWORD = prop("mentorPassword", "sheker123");

    // ── Admin credentials ────────────────────────────────────────────────────
    public static final String ADMIN_EMAIL    = prop("adminEmail",    "admin@test.com");
    public static final String ADMIN_PASSWORD = prop("adminPassword", "Admin@1234");

    // ── Registration test data ───────────────────────────────────────────────
    public static final String NEW_STUDENT_NAME     = "Auto Student";
    public static final String NEW_STUDENT_EMAIL    = "autostudent+" + System.currentTimeMillis() + "@test.com";
    public static final String NEW_STUDENT_PASSWORD = "Test@1234";

    public static final String NEW_MENTOR_NAME     = "Auto Mentor";
    public static final String NEW_MENTOR_EMAIL    = "autoMentor+" + System.currentTimeMillis() + "@test.com";
    public static final String NEW_MENTOR_PASSWORD = "Test@1234";

    // ── Invalid / edge-case data ─────────────────────────────────────────────
    public static final String INVALID_EMAIL    = "notanemail";
    public static final String WRONG_PASSWORD   = "WrongPass99";
    public static final String SHORT_PASSWORD   = "abc";
    public static final String SHORT_NAME       = "A";

    private TestDataProvider() {}

    private static String prop(String key, String defaultValue) {
        return System.getProperty(key, defaultValue);
    }
}
