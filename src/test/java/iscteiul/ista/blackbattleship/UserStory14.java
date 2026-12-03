package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class UserStory14 {

    private WebDriver driver;

    public UserStory14(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://papergames.io/en/chat");
    }

    public boolean isChatInterfaceDisplayed() {
        return !driver.findElements(
                By.xpath("//*[normalize-space()='Messaging']")
        ).isEmpty()
                &&
                (
                        !driver.findElements(
                                By.xpath("//*[normalize-space()='No messages']")
                        ).isEmpty()
                                ||
                                !driver.findElements(
                                        By.xpath("//*[contains(text(),'Add friends to start chatting!')]")
                                ).isEmpty()
                );
    }

    public boolean isAuthenticationMessageDisplayed() {
        return !driver.findElements(
                By.xpath("//*[contains(text(),'You are not authenticated')]")
        ).isEmpty();
    }
}
