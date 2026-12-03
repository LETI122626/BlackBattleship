package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class UserStory13Test {

    private WebDriver driver;
    private UserStory13 friendsPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

        friendsPage = new UserStory13(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }



    @Test
    public void accessFriendsPage() {
        friendsPage.open();

        // Verify that the friends page opens
        assertTrue(driver.getCurrentUrl().contains("/en/friends"));

        // Verify that the page displays the authentication message
        WebElement authMessage = driver.findElement(
                By.xpath("//*[contains(text(), 'You are not authenticated')]")
        );

        assertTrue(authMessage.isDisplayed());
    }
}


