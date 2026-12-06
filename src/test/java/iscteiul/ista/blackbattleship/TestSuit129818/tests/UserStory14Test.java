
package iscteiul.ista.blackbattleship.TestSuit129818.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.TestSuit129818.pages.UserStory14;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Page Test Class for User Story 14 using Selenide.
 * Tests access to the chat page.
 */
public class UserStory14Test {

    private UserStory14 chatPage;

    /**
     * Configures the browser before each test.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "708x772";
        Configuration.timeout = 10000;
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
    }

    /**
     * Tests whether the chat page opens successfully.
     */
    @Test
    public void accessChatPage() {

        // Open the chat page
        chatPage = UserStory14.openPage();

        // Verify that the chat page is open
        chatPage.verifyChatPageOpen();
    }
}
