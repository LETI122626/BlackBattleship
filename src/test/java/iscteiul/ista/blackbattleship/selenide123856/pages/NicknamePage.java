package iscteiul.ista.blackbattleship.selenide123856.pages;

import com.codeborne.selenide.SelenideElement;
import iscteiul.ista.blackbattleship.suite113183.pages.Cookies;
import org.openqa.selenium.support.FindBy;
import java.time.Duration;

import static com.codeborne.selenide.Condition.*;

/**
 * Page Object responsible for guest nickname registration.
 */
public class NicknamePage {

    @FindBy(css = ".w-100:nth-child(1) .flex-grow-1")
    private SelenideElement playButton;

    @FindBy(css = "app-guest-registration-dialog input")
    private SelenideElement nicknameInput;

    @FindBy(css = ".p-3 > .btn")
    private SelenideElement confirmButton;

    @FindBy(css = "app-guest-registration-dialog")
    private SelenideElement registrationDialog;

    @FindBy(xpath = "//button[normalize-space()='Do not consent']")
    private SelenideElement cookieButton;

    @FindBy(xpath = "//button[normalize-space()='Leave room']")
    private SelenideElement leaveRoomButton;

    /**
     * Opens the guest registration dialog.
     */
    public void openRegistration() {
        playButton.shouldBe(visible, enabled).click();
    }

    /**
     * Enters the player's nickname.
     *
     * @param nickname the desired nickname
     */
    public void enterNickname(String nickname) {
        nicknameInput.shouldBe(visible).setValue(nickname);
    }

    /**
     * Verifies the entered nickname.
     *
     * @param nickname the expected nickname
     */
    public void verifyNickname(String nickname) {
        nicknameInput.shouldHave(exactValue(nickname));
    }

    /**
     * Confirms the guest registration.
     */
    public void confirmNickname() {
        confirmButton.shouldBe(visible, enabled).click();
    }

    /**
     * Rejects optional cookies if the consent dialog appears.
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
     * Verifies that registration closes and handles cookies.
     */
    /**
     * Verifies registration, handles cookies and leaves the room.
     */
    public void verifyRegistrationClosed() {
        registrationDialog.should(disappear);
        handleCookies();
        leaveRoom();
    }

    /**
     * Leaves the game room if the player is inside one.
     */
    public void leaveRoom() {
        if (leaveRoomButton.is(visible, Duration.ofSeconds(10))) {
            leaveRoomButton.shouldBe(enabled).click();
            leaveRoomButton.should(disappear);
        }
    }
}