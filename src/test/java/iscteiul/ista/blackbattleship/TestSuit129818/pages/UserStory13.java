
package iscteiul.ista.blackbattleship.TestSuit129818.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.*;

/**
 * Page Object Class for User Story 13 using Selenide.
 * Represents the Friends page of the application.
 */
public class UserStory13 {

    @FindBy(xpath = "//*[contains(normalize-space(.),'Friends')]")
    private SelenideElement friendsHeading;

    /**
     * Opens the Friends page.
     */
    public static UserStory13 openPage() {
        UserStory13 page = open(
                "https://papergames.io/en/friends",
                UserStory13.class
        );

        webdriver().shouldHave(urlContaining("/en/friends"));

        return page;
    }

    /**
     * Verifies that the Friends element is present.
     */
    public void verifyFriendsHeading() {
        friendsHeading.shouldBe(exist);
    }
}
