package iscteiul.ista.blackbattleship.selenide123856.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import iscteiul.ista.blackbattleship.selenide123856.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.selenide123856.pages.NicknamePage;

import static com.codeborne.selenide.Selenide.*;

/**
 * Acceptance test for User Story 2 using Selenide.
 */
@Epic("BlackBattleship")
@Feature("Player Registration")
public class UserStoryTest2 {

    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;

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
        nicknamePage = page(NicknamePage.class);
    }

    /**
     * Verifies that a guest can enter and confirm
     * a nickname before playing Battleship.
     */
    @Test
    @Story("US2 - Define nickname")
    @Description("Verifies guest nickname registration.")
    @Severity(SeverityLevel.CRITICAL)
    public void userStoryTest2() {
        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        nicknamePage.openRegistration();
        nicknamePage.enterNickname("123856");
        nicknamePage.verifyNickname("123856");
        nicknamePage.confirmNickname();
        nicknamePage.verifyRegistrationClosed();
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