
package iscteiul.ista.blackbattleship.TestSuit129818.pages;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.*;

/**
 * Page Object Class for User Story 14 using Selenide.
 * Represents the chat page of the application.
 */
public class UserStory14 {

    /**
     * Opens the chat page.
     */
    public static UserStory14 openPage() {
        return open(
                "https://papergames.io/en/chat",
                UserStory14.class
        );
    }

    /**
     * Verifies that the browser is on the chat page.
     */
    public void verifyChatPageOpen() {
        webdriver().shouldHave(urlContaining("/en/chat"));
    }
}
