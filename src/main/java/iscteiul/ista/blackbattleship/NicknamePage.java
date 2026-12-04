import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object representing the guest registration dialog
 * on PaperGames.io.
 *
 * @author LETI-123856
 */
public class NicknamePage {

    private final WebDriverWait wait;

    private final By playButton =
            By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    private final By nicknameInput =
            By.cssSelector("app-guest-registration-dialog input");

    private final By confirmButton =
            By.cssSelector(".p-3 > .btn");

    private final By registrationDialog =
            By.cssSelector("app-guest-registration-dialog");

    /**
     * Initializes the Nickname Page Object.
     *
     * @param driver WebDriver instance
     */
    public NicknamePage(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the guest registration dialog.
     */
    public void openRegistration() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(playButton))
                .click();
    }

    /**
     * Introduces the player's nickname.
     *
     * @param nickname player's nickname
     */
    public void enterNickname(String nickname) {
        WebElement input = wait.until(ExpectedConditions
                .visibilityOfElementLocated(nicknameInput));

        input.clear();
        input.sendKeys(nickname);
    }

    /**
     * Returns the nickname introduced in the input.
     *
     * @return nickname value
     */
    public String getNickname() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(nicknameInput))
                .getDomProperty("value");
    }

    /**
     * Confirms the player's nickname.
     */
    public void confirmNickname() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(confirmButton))
                .click();
    }

    /**
     * Checks whether the registration dialog has closed.
     *
     * @return true if the dialog is no longer visible
     */
    public boolean isRegistrationClosed() {
        return wait.until(ExpectedConditions
                .invisibilityOfElementLocated(registrationDialog));
    }
}