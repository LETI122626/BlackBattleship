package iscteiul.ista.blackbattleship.selenide123856.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import iscteiul.ista.blackbattleship.selenide123856.pages.BattleshipPage;

import static com.codeborne.selenide.Selenide.*;

/**
 * Acceptance test for User Story 1 using Selenide.
 */
@Epic("BlackBattleship")
@Feature("Access Battleship")
public class UserStoryTest1 {

    private BattleshipPage battleshipPage;

    /**
     * Configures Selenide and the Allure listener.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "firefox";
        Configuration.browserSize = "570x692";
        Configuration.timeout = 15000;

        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide()
                        .screenshots(true)
                        .savePageSource(true)
        );

        battleshipPage = page(BattleshipPage.class);
    }

    /**
     * Verifies access to the Battleship game
     * and the availability of its play options.
     */
    @Test
    @Story("US1 - Access the Battleship game")
    @Description("Verifies that the user can access Battleship.")
    @Severity(SeverityLevel.CRITICAL)
    public void userStoryTest1() {
        battleshipPage.openHomePage();
        battleshipPage.openBattleship();
        battleshipPage.verifyPageTitle();
        battleshipPage.verifyPlayOptions();
    }

    /**
     * Closes the browser and removes the Allure listener.
     */
    @AfterEach
    public void tearDown() {
        closeWebDriver();
        SelenideLogger.removeListener("AllureSelenide");
    }
}
