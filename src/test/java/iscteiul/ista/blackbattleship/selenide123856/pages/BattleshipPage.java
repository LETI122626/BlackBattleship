package iscteiul.ista.blackbattleship.selenide123856.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;
import iscteiul.ista.blackbattleship.suite113183.pages.Cookies;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

/**
 * Page Object for the Battleship game page.
 * Implements interactions using Selenide.
 */
public class BattleshipPage {

    @FindBy(css = ".game-item:nth-child(1) .thumbnail")
    private SelenideElement battleshipGame;

    @FindBy(css = ".h3")
    private SelenideElement pageTitle;

    @FindBy(css = ".w-100:nth-child(1) .flex-grow-1")
    private SelenideElement playOption1;

    @FindBy(xpath = "//button[normalize-space()='Do not consent']")
    private SelenideElement cookieButton;

    @FindBy(css = ".w-100:nth-child(2) > .btn .flex-grow-1")
    private SelenideElement playOption2;

    /**
     * Opens the PaperGames homepage.
     */
    public void openHomePage() {
        open("https://papergames.io/en/");
    }

    /**
     * Opens the Battleship game.
     */
    public void openBattleship() {
        battleshipGame.shouldBe(visible, enabled).click();
    }

    /**
     * Verifies the Battleship page title.
     */
    public void verifyPageTitle() {
        pageTitle.shouldBe(visible)
                .shouldHave(exactText("Battleship Online"));
    }

    public void handleCookies() {
        if (cookieButton.is(visible, Duration.ofSeconds(5))) {
            cookieButton.shouldBe(enabled).click();
            cookieButton.should(disappear);
        } else {
            Cookies.aceitarSeVisivel(5000);
        }
    }

    /**
     * Verifies that both play options are visible.
     */
    public void verifyPlayOptions() {
        playOption1.shouldBe(visible);
        playOption2.shouldBe(visible);
    }
}