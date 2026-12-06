package iscteiul.ista.blackbattleship.selenide123856.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.*;
import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.WebDriverConditions.*;

/**
 * Page Object responsible for accessing the main shop.
 */
public class ShopPage {

    @FindBy(xpath = "//app-header-nav/mat-toolbar/span/button")
    private SelenideElement menuButton;

    @FindBy(xpath = "//app-sidenav//ul[2]/li[2]/a")
    private SelenideElement shopLink;

    /**
     * Opens the navigation menu.
     */
    public void openMenu() {
        menuButton.shouldBe(visible, enabled).click();
    }

    /**
     * Opens the main shop page.
     */
    public void openShop() {
        shopLink.shouldBe(visible, enabled).click();
    }

    /**
     * Verifies that the main shop page is opened.
     */
    public void verifyShopPage() {
        webdriver().shouldHave(urlContaining("/en/shop"));
    }
}