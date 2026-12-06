package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserStory15 {

    private WebDriver driver;

    public UserStory15(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://papergames.io/en/blog/ranka");
    }

    public boolean isRankaArticleDisplayed() {
        return !driver.findElements(
                By.xpath("//h1[normalize-space()='RANKA']")
        ).isEmpty()
                &&
                !driver.findElements(
                        By.xpath("//h2[contains(normalize-space(),'How to earn RANKA points?')]")
                ).isEmpty();
    }
}
