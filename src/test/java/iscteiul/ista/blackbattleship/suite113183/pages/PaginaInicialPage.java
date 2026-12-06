package iscteiul.ista.blackbattleship.suite113183.pages;

import com.codeborne.selenide.SelenideElement;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.page;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Pagina-objeto (Page Object Model + Page Factory) da pagina inicial do PaperGames.io.
 * <p>
 * Os elementos sao declarados com {@link FindBy} e inicializados pelo Selenide atraves de
 * {@code page(PaginaInicialPage.class)}. Cada metodo de navegacao devolve a pagina-objeto
 * da pagina de destino.
 */
public class PaginaInicialPage {

    /** URL da pagina inicial do PaperGames.io em ingles. */
    public static final String URL = "https://papergames.io/en/";

    /** Link "Shop" da barra lateral de navegacao. */
    @FindBy(css = "a.nav-link[href='/en/shop']")
    private SelenideElement linkLoja;

    /** Link "Remove ads" do rodape (plano Plus). */
    @FindBy(css = "a.text-reset[href='/en/pricing/plus']")
    private SelenideElement linkPlanoPlus;

    /** Botao "Learn more" do plano Gruppo. */
    @FindBy(css = "a.btn-secondary[href='/en/pricing/gruppo']")
    private SelenideElement botaoPlanoGruppo;

    /** Link "API" do menu (Games as a Service); o do rodape abre noutro separador. */
    @FindBy(xpath = "//a[@href='/en/pricing/games-as-a-service' and not(@target)]")
    private SelenideElement linkGamesAsAService;

    /** Link "Privacy" do rodape. */
    @FindBy(xpath = "//a[@href='/en/blog/privacy-policy']")
    private SelenideElement linkPrivacidade;

    /** Link "Terms & conditions" do rodape. */
    @FindBy(xpath = "//a[@href='/en/blog/terms-conditions']")
    private SelenideElement linkTermos;

    /** Link "Content moderation" do rodape. */
    @FindBy(xpath = "//a[@href='/en/blog/content-moderation-policy']")
    private SelenideElement linkModeracao;

    /**
     * Abre a pagina inicial e aceita os cookies se o banner aparecer.
     *
     * @return a pagina-objeto da pagina inicial
     */
    public static PaginaInicialPage abrir() {
        open(URL);
        Cookies.aceitarSeVisivel(6000);
        return page(PaginaInicialPage.class);
    }

    /**
     * Abre a loja atraves do link "Shop" da barra lateral.
     *
     * @return a pagina-objeto da loja
     */
    public LojaPage abrirLoja() {
        clicar(linkLoja);
        return page(LojaPage.class);
    }

    /**
     * Abre o plano Plus atraves do link "Remove ads" do rodape.
     *
     * @return a pagina-objeto generica da pagina de destino
     */
    public PaginaConteudoPage abrirPlanoPlus() {
        return navegar(linkPlanoPlus);
    }

    /**
     * Abre o plano Gruppo atraves do botao "Learn more".
     *
     * @return a pagina-objeto generica da pagina de destino
     */
    public PaginaConteudoPage abrirPlanoGruppo() {
        return navegar(botaoPlanoGruppo);
    }

    /**
     * Abre o plano Games as a Service atraves do link "API" do menu.
     *
     * @return a pagina-objeto generica da pagina de destino
     */
    public PaginaConteudoPage abrirGamesAsAService() {
        return navegar(linkGamesAsAService);
    }

    /**
     * Abre a pagina de um jogo atraves da sua miniatura na lista de jogos.
     *
     * @param caminho caminho do jogo no site (ex.: "connect4", "chess", "sudoku")
     * @return a pagina-objeto generica da pagina do jogo
     */
    public PaginaConteudoPage abrirJogo(String caminho) {
        return navegar($(".game-item a[href='/en/" + caminho + "']"));
    }

    /**
     * Abre a Politica de Privacidade atraves do rodape.
     *
     * @return a pagina-objeto generica da pagina de destino
     */
    public PaginaConteudoPage abrirPoliticaPrivacidade() {
        return navegar(linkPrivacidade);
    }

    /**
     * Abre os Termos e Condicoes atraves do rodape.
     *
     * @return a pagina-objeto generica da pagina de destino
     */
    public PaginaConteudoPage abrirTermosCondicoes() {
        return navegar(linkTermos);
    }

    /**
     * Abre a Politica de Moderacao de Conteudos atraves do rodape.
     *
     * @return a pagina-objeto generica da pagina de destino
     */
    public PaginaConteudoPage abrirPoliticaModeracao() {
        return navegar(linkModeracao);
    }

    /**
     * Clica num elemento e devolve a pagina-objeto generica da pagina de destino.
     *
     * @param elemento link ou botao a clicar
     * @return a pagina-objeto generica da pagina de destino
     */
    private PaginaConteudoPage navegar(SelenideElement elemento) {
        clicar(elemento);
        return page(PaginaConteudoPage.class);
    }

    /**
     * Desce ate ao elemento, espera que esteja visivel e clica, com pausas de ritmo humano.
     *
     * @param elemento elemento a clicar
     */
    private void clicar(SelenideElement elemento) {
        Cookies.aceitarSeVisivel();
        elemento.scrollIntoView("{block: 'center'}").shouldBe(visible);
        sleep(800);
        elemento.click();
        sleep(1500);
    }
}
