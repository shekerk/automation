package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for /student/profile
 * Element IDs from student-profile.component.html
 */
public class StudentProfilePage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "delete-profile-btn")
    private WebElement deleteProfileButton;

    @FindBy(id = "save-profile-btn")
    private WebElement saveProfileButton;

    @FindBy(id = "headline")
    private WebElement headlineInput;

    @FindBy(id = "student-profile-div-40")
    private WebElement errorBanner;

    @FindBy(id = "student-profile-div-39")
    private WebElement successBanner;

    @FindBy(id = "student-profile-button-4")
    private WebElement backButton;

    public StudentProfilePage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        try {
            wait.waitForUrlContains("/student/profile");
            wait.waitForVisible(saveProfileButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns true if the Delete Profile button is present and visible. */
    public boolean isDeleteButtonVisible() {
        try {
            return wait.waitForVisible(deleteProfileButton).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /** Returns true if a Deactivate / Disable button exists anywhere on the page. */
    public boolean isDeactivateOptionPresent() {
        try {
            driver.findElement(org.openqa.selenium.By.xpath(
                "//*[contains(translate(text(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'DEACTIVATE')]"
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickDeleteProfile() {
        wait.waitForClickable(deleteProfileButton).click();
    }

    public boolean isErrorBannerDisplayed() {
        try {
            return wait.waitForVisible(errorBanner).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorText() {
        return errorBanner.getText();
    }
}
