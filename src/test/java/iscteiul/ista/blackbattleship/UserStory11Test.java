package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Tests for User Story 11: access to the general match history page.
 */
public class UserStory11Test {

    private static final String CHROME_PROFILE_PATH = "C:\\Selenium\\ChromeProfile";
    private static final int WINDOW_WIDTH = 708;
    private static final int WINDOW_HEIGHT = 691;

    private WebDriver driver;
    private UserStory11 matchHistoryPage;

    /**
     * Configures the browser before each test.
     */
    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--user-data-dir=" + CHROME_PROFILE_PATH);

        driver = new ChromeDriver(options);
        matchHistoryPage = new UserStory11(driver);
        matchHistoryPage.setWindowSize(WINDOW_WIDTH, WINDOW_HEIGHT);
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void accessMatchHistory() {
        matchHistoryPage.openMatchHistory();

        assertEquals(
                "History",
                matchHistoryPage.getPageHeading(),
                "The page heading should display History."
        );
    }
}