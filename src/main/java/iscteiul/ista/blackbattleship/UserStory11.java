package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object for User Story 11.
 * Represents the general match history page.
 */
public class UserStory11 {

    private static final String MATCH_HISTORY_URL = "https://papergames.io/en/match-history";
    private static final Duration TIMEOUT = Duration.ofSeconds(10);

    private static final By PAGE_HEADING = By.cssSelector("h1");

    private final WebDriver driver;
    private final WebDriverWait wait;

    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, TIMEOUT);
    }

    /**
     * Opens the general match history page and waits
     * until the expected URL is loaded.
     */
    public void openMatchHistory() {
        driver.get(MATCH_HISTORY_URL);

        wait.until(
                ExpectedConditions.urlContains("/en/match-history")
        );
    }

    /** Sets the browser window size. */
    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    /** Waits for the page heading to be visible and returns its text. */
    public String getPageHeading() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_HEADING))
                .getText();
    }
}