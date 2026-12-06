
package iscteiul.ista.blackbattleship.TestSuit129818.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.*;

/**
 * Page Object Class for User Story 15 using Selenide.
 * Represents the RANKA article page.
 */
public class UserStory15 {

    @FindBy(xpath = "//*[contains(normalize-space(.),'RANKA')]")
    private SelenideElement rankaTitle;

    @FindBy(xpath = "//*[contains(normalize-space(.),'How to earn RANKA points?')]")
    private SelenideElement rankaPointsHeading;

    /**
     * Opens the RANKA article page.
     */
    public static UserStory15 openPage() {
        UserStory15 page = open(
                "https://papergames.io/en/blog/ranka",
                UserStory15.class
        );

        webdriver().shouldHave(urlContaining("/en/blog/ranka"));

        return page;
    }

    /**
     * Scrolls to the top of the page.
     */
    public void scrollToTop() {
        executeJavaScript("window.scrollTo(0,0)");
    }

    /**
     * Verifies that the RANKA title is present.
     */
    public void verifyRankaTitle() {
        rankaTitle.shouldBe(exist);
    }

    /**
     * Verifies that the RANKA points heading is present.
     */
    public void verifyRankaPointsHeading() {
        rankaPointsHeading.shouldBe(exist);
    }
}
