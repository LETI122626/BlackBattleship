package iscteiul.ista.blackbattleship.selenide123856.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.*;

/**
 * Page Object responsible for accessing
 * the My Tournaments page.
 */
public class MyTournamentsPage {

    @FindBy(xpath = "//app-header-nav/mat-toolbar/span/button")
    private SelenideElement menuButton;

    @FindBy(xpath = "//app-sidenav//ul[3]/li[2]/a")
    private SelenideElement myTournamentsLink;

    /**
     * Opens the navigation menu.
     */
    public void openMenu() {
        menuButton.shouldBe(visible, enabled).click();
    }

    /**
     * Opens the My Tournaments page.
     */
    public void openMyTournaments() {
        myTournamentsLink.shouldBe(visible, enabled).click();
    }

    /**
     * Verifies that the My Tournaments page is opened.
     */
    public void verifyMyTournamentsPage() {
        webdriver().shouldHave(urlContaining("/t/my-tournaments"));
    }
}