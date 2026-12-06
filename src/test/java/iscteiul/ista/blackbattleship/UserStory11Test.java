
package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test Class for User Story 11.
 * Tests access to the general match history page.
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 matchHistoryPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().maximize();

        driver.manage().timeouts()
                .implicitlyWait(Duration.ofSeconds(10));

        matchHistoryPage = new UserStory11(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Tests whether the match history page opens
     * and displays the authentication message.
     */
    @Test
    public void accessMatchHistory() {

        matchHistoryPage.openMatchHistory();

        matchHistoryPage.waitForAuthenticationMessage();

        assertTrue(
                matchHistoryPage.getCurrentUrl().contains("/en/match-history"),
                "The match history URL is incorrect."
        );

        assertTrue(
                matchHistoryPage.getPageText()
                        .contains("You are not authenticated"),
                "The authentication message was not displayed."
        );
    }
}
