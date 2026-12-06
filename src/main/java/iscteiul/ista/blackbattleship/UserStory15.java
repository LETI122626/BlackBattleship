
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

/**
 * Page Object Class for User Story 15.
 * Represents the RANKA article page.
 * Contains the locators and operations used to interact
 * with the RANKA article.
 */
public class UserStory15 {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locators of the RANKA article elements
    private By rankaTitle = By.xpath(
            "//*[contains(normalize-space(.),'RANKA')]"
    );

    private By rankaPointsHeading = By.xpath(
            "//*[contains(normalize-space(.),'How to earn RANKA points?')]"
    );

    /**
     * Constructor of the RANKA page.
     *
     * @param driver WebDriver instance used to control the browser
     */
    public UserStory15(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the RANKA article page and waits for it to load.
     */
    public void open() {
        driver.get("https://papergames.io/en/blog/ranka");

        wait.until(ExpectedConditions.urlContains("/en/blog/ranka"));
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
     * Scrolls to the top of the page.
     */
    public void scrollToTop() {
        ((JavascriptExecutor) driver).executeScript(
                "window.scrollTo(0,0)"
        );
    }

    /**
     * Checks whether the RANKA title is present on the page.
     *
     * @return true if the title is present, false otherwise
     */
    public boolean isRankaTitlePresent() {
        return !wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(rankaTitle)
        ).isEmpty();
    }

    /**
     * Checks whether the heading about earning RANKA points is present.
     *
     * @return true if the heading is present, false otherwise
     */
    public boolean isRankaPointsHeadingPresent() {
        return !wait.until(
                ExpectedConditions.presenceOfAllElementsLocatedBy(rankaPointsHeading)
        ).isEmpty();
    }
}
