import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Black-box test for User Story 9:
 * Access the My Tournaments page.
 *
 * @author LETI-123856
 */
public class UserStoryTest9 {

    private WebDriver driver;
    private BattleshipPage battleshipPage;
    private NicknamePage nicknamePage;
    private MyTournamentsPage tournamentsPage;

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
        tournamentsPage = new MyTournamentsPage(driver);
    }

    /**
     * Verifies that a player can access
     * the My Tournaments page.
     */
    @Test
    public void userStoryTest9() {

        // Prepare the guest session
        battleshipPage.openHomePage();
        battleshipPage.openBattleship();

        nicknamePage.openRegistration();
        nicknamePage.enterNickname("123856");
        nicknamePage.confirmNickname();

        assertTrue(nicknamePage.isRegistrationClosed());

        // Access My Tournaments
        tournamentsPage.openMenu();
        tournamentsPage.openMyTournaments();

        assertTrue(
                tournamentsPage.isMyTournamentsPageOpened()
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