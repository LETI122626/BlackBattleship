package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class for User Story 11.
 * Represents the general match history page.
 */
public class UserStory11 {

    private WebDriver driver;

    private final String url =
            "https://papergames.io/en/match-history";

    private final By pageMessage =
            By.tagName("body");

    public UserStory11(WebDriver driver) {
        this.driver = driver;
    }

    /**
     * Opens the general match history page.
     */
    public void openMatchHistory() {
        driver.get(url);
    }

    /**
     * Waits until the authentication message is displayed.
     */
    public void waitForAuthenticationMessage() {
        WebDriverWait wait =
                new WebDriverWait(driver, Duration.ofSeconds(10));

        wait.until(ExpectedConditions.textToBePresentInElementLocated(
                pageMessage, "You are not authenticated"));
    }

    /**
     * Returns the text displayed on the page.
     */
    public String getPageText() {
        return driver.findElement(pageMessage).getText();
    }

    /**
     * Returns the current browser URL.
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
