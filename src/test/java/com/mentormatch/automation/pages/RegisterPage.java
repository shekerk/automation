package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for /auth/register
 * Element IDs come from register.component.html.
 */
public class RegisterPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "fullName")
    private WebElement fullNameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "role")
    private WebElement roleSelect;

    @FindBy(id = "register-submit-btn")
    private WebElement submitButton;

    @FindBy(id = "register-error")
    private WebElement errorMessage;

    @FindBy(id = "register-success")
    private WebElement successMessage;

    @FindBy(id = "register-a-36")
    private WebElement signInLink;

    @FindBy(id = "register-h1-4")
    private WebElement brandHeading;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public RegisterPage open(String baseUrl) {
        driver.get(baseUrl + "/auth/register");
        return this;
    }

    public boolean isLoaded() {
        wait.waitForVisible(brandHeading);
        return brandHeading.isDisplayed();
    }

    public void enterFullName(String name) {
        wait.waitForVisible(fullNameInput).clear();
        fullNameInput.sendKeys(name);
    }

    public void enterEmail(String email) {
        wait.waitForVisible(emailInput).clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.waitForVisible(passwordInput).clear();
        passwordInput.sendKeys(password);
    }

    public void selectRole(String role) {
        wait.waitForClickable(roleSelect);
        new org.openqa.selenium.support.ui.Select(roleSelect).selectByValue(role);
    }

    public void clickCreateAccount() {
        wait.waitForClickable(submitButton).click();
    }

    public void register(String name, String email, String password, String role) {
        enterFullName(name);
        enterEmail(email);
        enterPassword(password);
        selectRole(role);
        clickCreateAccount();
    }

    public boolean isErrorDisplayed() {
        try {
            return wait.waitForVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSuccessDisplayed() {
        try {
            return wait.waitForVisible(successMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorText() {
        return errorMessage.getText();
    }

    public String getSuccessText() {
        return successMessage.getText();
    }

    public void clickSignInLink() {
        wait.waitForClickable(signInLink).click();
    }
}
