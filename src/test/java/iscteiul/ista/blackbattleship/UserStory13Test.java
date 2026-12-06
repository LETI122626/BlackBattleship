
package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class for User Story 13.
 * Contains the JUnit tests for the Friends page,
 * using the methods defined in the UserStory13 Page Object.
 */
public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 friendsPage;

    /**
     * Initializes the browser and the Friends page before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        friendsPage = new UserStory13(driver);
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Tests whether the Friends page contains the Friends element.
     */
    @Test
    public void accessFriendsPage() {

        // Open the Friends page
        friendsPage.open();

        // Set the browser window size
        friendsPage.setWindowSize(708, 691);

        // Verify that the Friends element is present
        assertTrue(
                friendsPage.isFriendsHeadingPresent(),
                "The Friends element should be present on the page."
        );
    }
}
