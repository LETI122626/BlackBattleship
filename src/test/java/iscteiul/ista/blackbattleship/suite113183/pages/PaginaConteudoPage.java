package iscteiul.ista.blackbattleship.suite113183.pages;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

/**
 * Pagina-objeto (Page Object Model + Page Factory) generica para paginas de conteudo
 * com um titulo principal: planos de subscricao, paginas de jogos e politicas legais.
 */
public class PaginaConteudoPage {

    /** Titulo principal (h1) da pagina. */
    @FindBy(css = "h1")
    private SelenideElement titulo;

    /**
     * Devolve o elemento do titulo principal da pagina.
     *
     * @return elemento h1 da pagina
     */
    public SelenideElement titulo() {
        return titulo;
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
