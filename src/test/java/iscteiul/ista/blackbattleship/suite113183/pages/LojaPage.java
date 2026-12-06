package iscteiul.ista.blackbattleship.suite113183.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Pagina-objeto (Page Object Model + Page Factory) da loja do PaperGames.io ({@code /en/shop}).
 */
public class LojaPage {

    /** Link para a seccao de moedas virtuais. */
    @FindBy(xpath = "//a[contains(@href,'/en/shop/virtual-coins')]")
    private SelenideElement linkMoedas;

    /**
     * Abre a seccao de moedas virtuais da loja.
     *
     * @return a pagina-objeto das moedas virtuais
     */
    public MoedasVirtuaisPage abrirMoedasVirtuais() {
        Cookies.aceitarSeVisivel(3000);
        linkMoedas.shouldBe(visible).click();
        sleep(1500);
        return page(MoedasVirtuaisPage.class);
    }
}
