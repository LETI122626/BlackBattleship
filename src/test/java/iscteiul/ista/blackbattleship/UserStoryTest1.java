import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Black-box test for User Story 1:
 * Access the Battleship game.
 *
 * @author LETI-123856
 */
public class UserStoryTest1 {

    private WebDriver driver;
    private BattleshipPage battleshipPage;

    /**
     * Initializes the browser and Page Object.
     */
    @BeforeEach
    public void setUp() {
        driver = new FirefoxDriver();

        driver.manage().window()
                .setSize(new Dimension(570, 692));

        battleshipPage = new BattleshipPage(driver);
    }

    /**
     * Verifies that the user can access the Battleship
     * page and that the play options are displayed.
     */
    @Test
    public void userStoryTest1() {

        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        assertEquals(
                "Battleship Online",
                battleshipPage.getPageTitle()
        );

        assertTrue(
                battleshipPage.isPlayOption1Visible()
        );

        assertTrue(
                battleshipPage.isPlayOption2Visible()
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