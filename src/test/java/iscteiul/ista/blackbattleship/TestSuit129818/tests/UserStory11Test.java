package iscteiul.ista.blackbattleship.TestSuit129818.tests;

import com.codeborne.selenide.Configuration;
import iscteiul.ista.blackbattleship.TestSuit129818.pages.UserStory11;
import iscteiul.ista.blackbattleship.selenide123856.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.selenide123856.pages.NicknamePage;
import iscteiul.ista.blackbattleship.suite113183.pages.Cookies;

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

    private UserStory11 matchHistoryPage;
    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;

    /**
     * Configures the browser before each test.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "708x691";
        Configuration.timeout = 15000;
        Configuration.browserCapabilities = new ChromeOptions();

        battleshipPage = page(BattleshipPage.class);
        nicknamePage = page(NicknamePage.class);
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
     * Creates a guest session and verifies access
     * to the match history page.
     */
    @Test
    public void accessMatchHistory() {

        // Open Battleship
        battleshipPage.openHomePage();
        Cookies.aceitarSeVisivel(5000);

        battleshipPage.openBattleship();
        Cookies.aceitarSeVisivel(5000);

        // Create a guest session
        nicknamePage.openRegistration();
        nicknamePage.enterNickname("129818");
        nicknamePage.verifyNickname("129818");
        nicknamePage.confirmNickname();

        // Wait for the registration dialog to close
        $("app-guest-registration-dialog")
                .should(com.codeborne.selenide.Condition.disappear);

        // Accept cookies using the shared Cookies class
        Cookies.aceitarSeVisivel(5000);

        // Leave the room using your NicknamePage
        nicknamePage.leaveRoom();

        // Open the match history
        matchHistoryPage = UserStory11.openPage();

        // Verify the acceptance criteria
        matchHistoryPage.verifyHistoryOrAuthentication();
    }
}