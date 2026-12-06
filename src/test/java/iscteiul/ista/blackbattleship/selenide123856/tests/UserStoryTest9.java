package iscteiul.ista.blackbattleship.selenide123856.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import iscteiul.ista.blackbattleship.selenide123856.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.selenide123856.pages.NicknamePage;
import iscteiul.ista.blackbattleship.selenide123856.pages.MyTournamentsPage;

import static com.codeborne.selenide.Selenide.*;

/**
 * Acceptance test for User Story 9 using Selenide.
 */
@Epic("BlackBattleship")
@Feature("Tournament Management")
public class UserStoryTest9 {

    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;
    private MyTournamentsPage myTournamentsPage;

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
        myTournamentsPage = page(MyTournamentsPage.class);
    }

    /**
     * Verifies that a registered guest can access
     * the My Tournaments page.
     */
    @Test
    @Story("US9 - Access My Tournaments")
    @Description("Verifies access to the My Tournaments page.")
    @Severity(SeverityLevel.NORMAL)
    public void userStoryTest9() {

        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        nicknamePage.openRegistration();
        nicknamePage.enterNickname("123856");
        nicknamePage.confirmNickname();
        nicknamePage.verifyRegistrationClosed();

        myTournamentsPage.openMenu();
        myTournamentsPage.openMyTournaments();
        myTournamentsPage.verifyMyTournamentsPage();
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