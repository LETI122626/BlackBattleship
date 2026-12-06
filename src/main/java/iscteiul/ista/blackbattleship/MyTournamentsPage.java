import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object representing the My Tournaments page
 * on PaperGames.io.
 *
 * @author LETI-123856
 */
public class MyTournamentsPage {

    private final WebDriverWait wait;

    private final By menuButton =
            By.xpath("//app-header-nav/mat-toolbar/span/button");

    private final By tournamentsLink =
            By.xpath("//app-sidenav//ul[3]/li[2]/a");

    /**
     * Initializes the My Tournaments Page Object.
     *
     * @param driver WebDriver instance
     */
    public MyTournamentsPage(WebDriver driver) {
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    /**
     * Opens the lateral navigation menu.
     */
    public void openMenu() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(menuButton))
                .click();
    }

    /**
     * Opens the My Tournaments page.
     */
    public void openMyTournaments() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(tournamentsLink))
                .click();
    }

    /**
     * Checks whether the My Tournaments page was reached.
     *
     * @return true if the expected URL is reached
     */
    public boolean isMyTournamentsPageOpened() {
        return wait.until(ExpectedConditions
                .urlContains("/t/my-tournaments"));
    }
}