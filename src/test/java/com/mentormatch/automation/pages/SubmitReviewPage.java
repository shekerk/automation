package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * Page Object for /student/review (Submit Review)
 * Element IDs from submit-review.component.html
 */
public class SubmitReviewPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "comment")
    private WebElement commentTextarea;

    @FindBy(id = "review-submit-btn")
    private WebElement submitButton;

    @FindBy(id = "submit-review-div-8")
    private WebElement successMessage;

    @FindBy(id = "submit-review-div-9")
    private WebElement errorMessage;

    public SubmitReviewPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        try {
            wait.waitForUrlContains("/review");
            wait.waitForVisible(submitButton);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickStar(int starNumber) {
        WebElement star = driver.findElement(
            org.openqa.selenium.By.id("star-" + starNumber));
        wait.waitForClickable(star).click();
    }

    public void enterComment(String text) {
        wait.waitForVisible(commentTextarea).clear();
        commentTextarea.sendKeys(text);
    }

    public int getCommentLength() {
        return commentTextarea.getAttribute("value").length();
    }

    public void clickSubmit() {
        wait.waitForClickable(submitButton).click();
    }

    public boolean isSuccessDisplayed() {
        try {
            return wait.waitForVisible(successMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isErrorDisplayed() {
        try {
            return wait.waitForVisible(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
