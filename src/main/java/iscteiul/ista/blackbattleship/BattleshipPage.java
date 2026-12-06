import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object representing the Battleship page
 * on PaperGames.io.
 *
 * @author LETI-123856
 */
public class BattleshipPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By battleshipGame =
            By.cssSelector(".game-item:nth-child(1) .thumbnail");

    private final By pageTitle =
            By.cssSelector(".h3");

    private final By playOption1 =
            By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    private final By playOption2 =
            By.cssSelector(".w-100:nth-child(2) > .btn .flex-grow-1");

    /**
     * Initializes the Battleship Page Object.
     *
     * @param driver WebDriver instance
     */
    public BattleshipPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(10));
    }

    /**
     * Opens the PaperGames homepage.
     */
    public void openHomePage() {
        driver.get("https://papergames.io/en/");
    }

    /**
     * Opens the Battleship game page.
     */
    public void openBattleship() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(battleshipGame))
                .click();
    }

    /**
     * Returns the title of the game page.
     *
     * @return page title
     */
    public String getPageTitle() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(pageTitle))
                .getText();
    }

    /**
     * Checks whether the first play option is visible.
     *
     * @return true if the option is visible
     */
    public boolean isPlayOption1Visible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(playOption1))
                .isDisplayed();
    }

    /**
     * Checks whether the second play option is visible.
     *
     * @return true if the option is visible
     */
    public boolean isPlayOption2Visible() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(playOption2))
                .isDisplayed();
    }
}
