package iscteiul.ista.blackbattleship.suite113183.pages;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

/**
 * Pagina-objeto (Page Object Model + Page Factory) da seccao de moedas virtuais
 * ({@code /en/shop/virtual-coins}).
 */
public class MoedasVirtuaisPage {

    /** Cartoes dos pacotes de moedas. */
    @FindBy(tagName = "app-currency-product")
    private ElementsCollection pacotes;

    /** Quantidade de moedas do primeiro pacote. */
    @FindBy(xpath = "(//app-currency-product//h4)[1]")
    private SelenideElement valorPrimeiroPacote;

    /**
     * Devolve a colecao dos pacotes de moedas apresentados.
     *
     * @return colecao Selenide dos cartoes de pacotes
     */
    public ElementsCollection pacotes() {
        return pacotes;
    }

    /**
     * Devolve o elemento com a quantidade de moedas do primeiro pacote.
     *
     * @return elemento h4 do primeiro pacote
     */
    public SelenideElement valorPrimeiroPacote() {
        return valorPrimeiroPacote;
    }

    /**
     * Devolve o URL atual do browser.
     *
     * @return URL da pagina aberta
     */
    public String url() {
        return WebDriverRunner.url();
    }
}
