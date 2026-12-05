import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Black-box test for User Story 2:
 * Define the player's nickname.
 *
 * @author LETI-123856
 */
public class UserStoryTest2 {

    private WebDriver driver;
    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;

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
    }

    /**
     * Verifies that a visitor can introduce and confirm
     * a nickname before starting a game.
     */
    @Test
    public void userStoryTest2() {

        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        nicknamePage.openRegistration();
        nicknamePage.enterNickname("123856");

        assertEquals(
                "123856",
                nicknamePage.getNickname()
        );

        nicknamePage.confirmNickname();

        assertTrue(
                nicknamePage.isRegistrationClosed()
        );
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