package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for /auth/login
 * Element IDs come from login.component.html.
 */
public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "login-submit-btn")
    private WebElement submitButton;

    @FindBy(id = "login-error")
    private WebElement errorMessage;

    @FindBy(id = "login-a-22")
    private WebElement registerLink;

    @FindBy(id = "login-h1-4")
    private WebElement brandHeading;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public LoginPage open(String baseUrl) {
        driver.get(baseUrl + "/auth/login");
        return this;
    }

    public boolean isLoaded() {
        wait.waitForVisible(brandHeading);
        return brandHeading.isDisplayed();
    }

    public void enterEmail(String email) {
        wait.waitForVisible(emailInput).clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.waitForVisible(passwordInput).clear();
        passwordInput.sendKeys(password);
    }

    public void clickSignIn() {
        wait.waitForClickable(submitButton).click();
    }

    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickSignIn();
    }

    public boolean isErrorDisplayed() {
        try {
            return wait.waitForVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorText() {
        return errorMessage.getText();
    }

    public void clickRegisterLink() {
        wait.waitForClickable(registerLink).click();
    }

    public boolean isSignInButtonEnabled() {
        return submitButton.isEnabled();
    }

    /** Returns true once the URL no longer contains /auth/login (redirect happened). */
    public boolean waitForRedirect() {
        return wait.waitForUrlContains("/student") ||
               wait.waitForUrlContains("/mentor") ||
               wait.waitForUrlContains("/admin");
    }
}
