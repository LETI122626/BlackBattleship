package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class UserStory14Test {

    private WebDriver driver;
    private UserStory14 chatPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

        chatPage = new UserStory14(driver);
    }

    @Test
    public void accessChatPage() {
        chatPage.open();

        assertTrue(driver.getCurrentUrl().contains("/en/chat"));

        assertTrue(
                chatPage.isChatInterfaceDisplayed()
                        || chatPage.isAuthenticationMessageDisplayed(),
                "Chat interface or authentication message should be displayed"
        );
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
