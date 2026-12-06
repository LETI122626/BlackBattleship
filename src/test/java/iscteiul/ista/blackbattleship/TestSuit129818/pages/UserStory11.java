package iscteiul.ista.blackbattleship.TestSuit129818.pages;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.suite113183.pages.Cookies;
import org.openqa.selenium.support.FindBy;

import java.time.Duration;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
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

    @FindBy(xpath = "//button[normalize-space()='Do not consent']")
    private SelenideElement cookieButton;

    @FindBy(xpath = "//*[self::button or self::a]"
            + "[normalize-space()='Log in' or "
            + "normalize-space()='Sign in' or "
            + "normalize-space()='Login']")
    private SelenideElement loginOption;

    /**
     * Opens the general match history page.
     */
    public static UserStory11 openPage() {

        UserStory11 page = open(
                MATCH_HISTORY_URL,
                UserStory11.class
        );

        page.handleCookies();

        return page;
    }

    /**
     * Handles the cookie consent banner.
     */
    public void handleCookies() {
        if (cookieButton.is(visible, Duration.ofSeconds(5))) {
            cookieButton.shouldBe(enabled).click();
            cookieButton.should(disappear);
        } else {
            Cookies.aceitarSeVisivel(5000);
        }
    }

    /**
     * Verifies that the history page or an
     * authentication option is displayed.
     */
    public void verifyHistoryOrAuthentication() {

        if (pageHeading.is(
                and("visible history heading",
                        visible, exactText("History")),
                Duration.ofSeconds(5))) {

            webdriver().shouldHave(
                    urlContaining("/en/match-history")
            );

        } else {
            loginOption.shouldBe(visible, enabled);
        }
    }
}