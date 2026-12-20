package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Page Test Class for User Story 15.
 * Tests access to the RANKA article page using
 * the methods defined in the UserStory15 Page Object.
 */
public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 rankaPage;

    /**
     * Initializes the browser and the RANKA page before each test.
     */
    @BeforeEach
    public void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");

        driver = new ChromeDriver(options);
        rankaPage = new UserStory15(driver);
    }

    /**
     * Closes the browser after each test.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Tests whether the RANKA article displays the expected elements.
     */
    @Test
    public void accessRankaPage() {

        // Open the RANKA article page
        rankaPage.open();

        // Set the browser window size
        rankaPage.setWindowSize(708, 772);

        // Scroll to the top of the page
        rankaPage.scrollToTop();

        // Verify that the RANKA title is present
        assertTrue(
                rankaPage.isRankaTitlePresent(),
                "The RANKA title should be present."
        );

        // Verify that the RANKA points heading is present
        assertTrue(
                rankaPage.isRankaPointsHeadingPresent(),
                "The heading about earning RANKA points should be present."
        );
    }
}