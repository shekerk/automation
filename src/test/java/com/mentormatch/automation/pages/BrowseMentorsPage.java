package com.mentormatch.automation.pages;

import com.mentormatch.automation.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

/**
 * Page Object for /student/mentors (BrowseMentors)
 * Element IDs come from browse-mentors.component.html.
 */
public class BrowseMentorsPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    @FindBy(id = "browse-mentors-h1-6")
    private WebElement pageHeading;

    @FindBy(id = "browse-mentors-button-4")
    private WebElement backButton;

    @FindBy(id = "filter-skill-input")
    private WebElement skillFilterInput;

    @FindBy(id = "filter-industry-select")
    private WebElement industryFilterSelect;

    @FindBy(id = "filter-available-checkbox")
    private WebElement availableCheckbox;

    @FindBy(id = "browse-mentors-button-23")
    private WebElement clearFiltersButton;

    @FindBy(css = ".mentor-card")
    private List<WebElement> mentorCards;

    @FindBy(id = "browse-mentors-div-41")
    private WebElement listMeta;

    public BrowseMentorsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WaitUtils(driver);
        PageFactory.initElements(driver, this);
    }

    public boolean isLoaded() {
        wait.waitForUrlContains("/mentors");
        wait.waitForVisible(pageHeading);
        return pageHeading.isDisplayed();
    }

    public void filterBySkill(String skill) {
        wait.waitForVisible(skillFilterInput).clear();
        skillFilterInput.sendKeys(skill);
    }

    public void filterByIndustry(String industry) {
        wait.waitForClickable(industryFilterSelect);
        new org.openqa.selenium.support.ui.Select(industryFilterSelect).selectByVisibleText(industry);
    }

    public void toggleAvailableOnly() {
        wait.waitForClickable(availableCheckbox).click();
    }

    public void clearFilters() {
        try {
            wait.waitForClickable(clearFiltersButton).click();
        } catch (Exception ignored) {
            // button only shown when filters are active
        }
    }

    public int getMentorCardCount() {
        return mentorCards.size();
    }

    public void clickMentorCard(int index) {
        wait.waitForClickable(mentorCards.get(index)).click();
    }

    public void clickViewProfileButton(String mentorId) {
        WebElement btn = driver.findElement(By.id("view-profile-btn-" + mentorId));
        wait.waitForClickable(btn).click();
    }

    public void clickBack() {
        wait.waitForClickable(backButton).click();
    }

    public String getListMetaText() {
        try {
            return wait.waitForVisible(listMeta).getText();
        } catch (Exception e) {
            return "";
        }
    }
}
