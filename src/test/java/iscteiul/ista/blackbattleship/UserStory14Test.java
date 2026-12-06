
package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class for User Story 14.
 * Tests access to the chat page using the methods
 * defined in the UserStory14 Page Object.
 */
public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 chatPage;

    /**
     * Initializes the browser and the chat page before each test.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        chatPage = new UserStory14(driver);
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
     * Tests whether the chat page opens successfully.
     */
    @Test
    public void accessChatPage() {

        // Open the chat page
        chatPage.open();

        // Set the browser window size
        chatPage.setWindowSize(708, 772);

        // Verify that the chat page is open
        assertTrue(
                chatPage.isChatPageOpen(),
                "The chat page should be open."
        );
    }
}
