import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object representing the PaperGames.io shop.
 *
 * @author LETI-123856
 */
public class ShopPage {

    private final WebDriverWait wait;

    private final By menuButton =
            By.xpath("//app-header-nav/mat-toolbar/span/button");

    private final By shopLink =
            By.xpath("//app-sidenav//ul[2]/li[2]/a");

    /**
     * Initializes the Shop Page Object.
     *
     * @param driver WebDriver instance
     */
    public ShopPage(WebDriver driver) {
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
     * Opens the main shop page.
     */
    public void openShop() {
        wait.until(ExpectedConditions
                        .elementToBeClickable(shopLink))
                .click();
    }

    /**
     * Checks whether the shop page was reached.
     *
     * @return true if the expected URL is reached
     */
    public boolean isShopPageOpened() {
        return wait.until(ExpectedConditions
                .urlContains("/en/shop"));
    }
}