package iscteiul.ista.blackbattleship.TestSuit129818.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.TestSuit129818.pages.UserStory15;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;

/**
 * Page Test Class for User Story 15 using Selenide.
 * Tests access to the RANKA article page.
 */
public class UserStory15Test {

    private UserStory15 rankaPage;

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
     * Tests whether the RANKA article displays
     * the expected elements.
     */
    @Test
    public void accessRankaPage() {

        // Open the RANKA article page
        rankaPage = UserStory15.openPage();

        // Scroll to the top of the page
        rankaPage.scrollToTop();

        // Verify that the RANKA title is present
        rankaPage.verifyRankaTitle();

        // Verify that the RANKA points heading is present
        rankaPage.verifyRankaPointsHeading();
    }
}
