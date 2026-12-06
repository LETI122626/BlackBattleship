
package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;
import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Page Object for User Story 13.
 * Represents the friends page.
 */
public class UserStory13 {

    private WebDriver driver;
    private WebDriverWait wait;

    public UserStory13(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void open() {
        driver.get("https://papergames.io/en/friends");
    }
}

