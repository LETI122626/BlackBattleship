
package iscteiul.ista.blackbattleship.TestSuit129818.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.TestSuit129818.pages.UserStory13;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Page Test Class for User Story 13 using Selenide.
 * Tests access to the Friends page.
 */
public class UserStory13Test {

    private UserStory13 friendsPage;

    /**
     * Configures the browser before each test.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "708x691";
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
     * Tests whether the Friends page contains
     * the Friends element.
     */
    @Test
    public void accessFriendsPage() {

        // Open the Friends page
        friendsPage = UserStory13.openPage();

        // Verify that the Friends element is present
        friendsPage.verifyFriendsHeading();
    }
}
