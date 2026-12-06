package iscteiul.ista.blackbattleship.selenide123856.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.*;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;

import iscteiul.ista.blackbattleship.selenide123856.pages.BattleshipPage;
import iscteiul.ista.blackbattleship.selenide123856.pages.NicknamePage;
import iscteiul.ista.blackbattleship.selenide123856.pages.ShopPage;

import static com.codeborne.selenide.Selenide.*;

/**
 * Acceptance test for User Story 16 using Selenide.
 */
@Epic("BlackBattleship")
@Feature("Shop")
public class UserStoryTest16 {

    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;
    private ShopPage shopPage;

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
        shopPage = page(ShopPage.class);
    }

    /**
     * Verifies that a registered guest can access
     * the main shop page.
     */
    @Test
    @Story("US16 - Explore the main shop")
    @Description("Verifies access to the main shop page.")
    @Severity(SeverityLevel.NORMAL)
    public void userStoryTest16() {

        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        nicknamePage.openRegistration();
        nicknamePage.enterNickname("123856");
        nicknamePage.confirmNickname();
        nicknamePage.verifyRegistrationClosed();

        shopPage.openMenu();
        shopPage.openShop();
        shopPage.verifyShopPage();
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