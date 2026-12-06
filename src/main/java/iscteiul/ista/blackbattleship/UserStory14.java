
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object Class for User Story 14.
 * Represents the chat page of the application.
 */
public class UserStory14 {

    private WebDriver driver;
    private WebDriverWait wait;

    /**
     * Constructor of the chat page.
     *
     * @param driver WebDriver instance used to control the browser
     */
    public UserStory14(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the chat page and waits for it to load.
     */
    public void open() {
        driver.get("https://papergames.io/en/chat");

        wait.until(ExpectedConditions.urlContains("/en/chat"));
    }

    /**
     * Sets the browser window size.
     *
     * @param width window width in pixels
     * @param height window height in pixels
     */
    public void setWindowSize(int width, int height) {
        driver.manage().window().setSize(new Dimension(width, height));
    }

    /**
     * Checks whether the browser is on the chat page.
     *
     * @return true if the current URL contains /en/chat
     */
    public boolean isChatPageOpen() {
        return wait.until(
                ExpectedConditions.urlContains("/en/chat")
        );
    }
}
