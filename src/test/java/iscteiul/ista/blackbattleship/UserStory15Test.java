package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class UserStory15Test {

    private WebDriver driver;
    private UserStory15 rankaPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        rankaPage = new UserStory15(driver);
    }

    @Test
    public void accessRankaPage() {
        rankaPage.open();

        assertTrue(
                driver.getCurrentUrl().contains("/en/blog/ranka")
        );

        assertTrue(
                rankaPage.isRankaArticleDisplayed(),
                "Ranka article should be displayed correctly"
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
