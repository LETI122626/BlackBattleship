import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Black-box test for User Story 16:
 * Explore the main shop.
 *
 * @author LETI-123856
 */
public class UserStoryTest16 {

    private WebDriver driver;
    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;
    private ShopPage shopPage;

    /**
     * Initializes the browser and Page Objects.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();

        driver.manage().window()
                .setSize(new Dimension(570, 692));

        battleshipPage = new BattleshipPage(driver);
        nicknamePage = new NicknamePage(driver);
        shopPage = new ShopPage(driver);
    }

    /**
     * Verifies that a player can access
     * the main shop page.
     */
    @Test
    public void userStoryTest16() {

        // Prepare the guest session
        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        nicknamePage.openRegistration();
        nicknamePage.enterNickname("123856");
        nicknamePage.confirmNickname();

        assertTrue(nicknamePage.isRegistrationClosed());

        // Access the main shop
        shopPage.openMenu();
        shopPage.openShop();

        assertTrue(shopPage.isShopPageOpened());
    }

    /**
     * Closes the browser after the test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}