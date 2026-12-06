package iscteiul.ista.blackbattleship;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object Class for User Story 11 using Selenium.
 * Represents the general match history page.
 */
public class UserStory11 {

    private static final String MATCH_HISTORY_URL =
            "https://papergames.io/en/match-history";

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(css = "h1")
    private WebElement pageHeading;

    /**
     * Initializes the Page Object.
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));

        PageFactory.initElements(driver, this);
    }

    /**
     * Configures the browser window size.
     */
    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(
                new Dimension(width, height));
    }

    /**
     * Opens the general match history page.
     */
    public void openMatchHistory() {
        driver.get(MATCH_HISTORY_URL);

        wait.until(ExpectedConditions.urlContains(
                "/en/match-history"));
    }

    /**
     * Returns the page heading.
     */
    public String getPageHeading() {
        return wait.until(
                ExpectedConditions.visibilityOf(pageHeading)
        ).getText();
    }
}