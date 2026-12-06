
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object Class for User Story 13.
 * Represents the Friends page of the application.
 */
public class UserStory13 {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locator of the Friends element
    private By friendsHeading = By.xpath(
            "//*[contains(normalize-space(.),'Friends')]"
    );

    /**
     * Constructor of the Friends page.
     *
     * @param driver WebDriver instance used to control the browser
     */
    public UserStory13(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the Friends page and waits for it to load.
     */
    public void open() {
        driver.get("https://papergames.io/en/friends");

        wait.until(ExpectedConditions.urlContains("/en/friends"));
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
     * Checks whether the Friends element is present on the page.
     *
     * @return true if the element is present, false otherwise
     */
    public boolean isFriendsHeadingPresent() {
        return !wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(friendsHeading)
        ).isEmpty();
    }
}
