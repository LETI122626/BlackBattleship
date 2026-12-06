
package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.WebDriverConditions.*;

/**
 * Page Object Class for User Story 11 using Selenide.
 * Represents the general match history page.
 */
public class UserStory11 {

    private static final String MATCH_HISTORY_URL =
            "https://papergames.io/en/match-history";

    @FindBy(css = "h1")
    private SelenideElement pageHeading;

    /**
     * Opens the general match history page.
     */
    public static UserStory11 openPage() {
        UserStory11 page = open(
                MATCH_HISTORY_URL,
                UserStory11.class
        );

        webdriver().shouldHave(urlContaining("/en/match-history"));

        return page;
    }

    /**
     * Verifies that the page heading displays History.
     */
    public void verifyPageHeading() {
        pageHeading.shouldBe(visible)
                .shouldHave(exactText("History"));
    }
}
