
package TestSuit129818.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.UserStory11;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import static com.codeborne.selenide.Selenide.*;

/**
 * Page Test Class for User Story 11 using Selenide.
 * Tests access to the general match history page.
 */
public class UserStory11Test {

    private static final String CHROME_PROFILE_PATH =
            "C:\\Selenium\\ChromeProfile";

    private UserStory11 matchHistoryPage;

    /**
     * Configures the browser before each test.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "708x691";
        Configuration.timeout = 10000;

        ChromeOptions options = new ChromeOptions();
        options.addArguments(
                "--user-data-dir=" + CHROME_PROFILE_PATH
        );

        Configuration.browserCapabilities = options;
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
        Configuration.browserCapabilities = new ChromeOptions();
    }

    /**
     * Tests access to the general match history page.
     */
    @Test
    public void accessMatchHistory() {

        // Open the match history page
        matchHistoryPage = UserStory11.openPage();

        // Verify that the page heading displays History
        matchHistoryPage.verifyPageHeading();
    }
}
