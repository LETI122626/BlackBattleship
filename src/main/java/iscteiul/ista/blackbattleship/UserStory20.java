package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 20 - Consultar planos de subscricao (Plus e Gruppo).
 * <p>
 * Como utilizador, quero consultar as paginas dos planos Plus, Gruppo e Games as a Service,
 * para comparar funcionalidades e precos de subscricao.
 * <p>
 * Esta classe concentra os localizadores (CSS) e as operacoes sobre as paginas web,
 * gravados no cenario UserStoryTest20 do ficheiro TestSuite_113183.side.
 */
public class UserStory20 {

    /** URL da pagina inicial do PaperGames.io em ingles. */
    private static final String BASE_URL = "https://papergames.io/en/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botao de consentimento do banner de cookies (so aparece na primeira visita). */
    private final By botaoConsentirCookies = By.cssSelector("button.fc-cta-consent");
    /** Dialogo do banner de cookies. */
    private final By dialogoCookies = By.cssSelector(".fc-dialog-content");
    /** Link "Remove ads" do rodape, que leva ao plano Plus. */
    private final By linkPlanoPlus = By.cssSelector("a.text-reset[href='/en/pricing/plus']");
    /** Botao "Learn more" da pagina inicial, que leva ao plano Gruppo. */
    private final By botaoPlanoGruppo = By.cssSelector("a.btn-secondary[href='/en/pricing/gruppo']");
    /**
     * Link "API" do menu, que leva ao plano Games as a Service.
     * O link equivalente do rodape abre noutro separador (target=_blank), por isso e excluido.
     */
    private final By linkGamesAsAService =
            By.xpath("//a[@href='/en/pricing/games-as-a-service' and not(@target)]");
    /** Titulo principal da pagina aberta. */
    private final By titulo = By.cssSelector("h1");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instancia do WebDriver usada para interagir com o browser
     */
    public UserStory20(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abertura da pagina inicial do PaperGames (tambem usada para voltar a ela).
     * Aceita os cookies caso o banner apareca.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
        aceitarCookiesSeVisivel();
        pausaHumana(1500);
    }

    /**
     * Abri o plano Plus atraves do link "Remove ads" do rodape.
     */
    public void abrirPlanoPlus() {
        clicar(linkPlanoPlus);
    }

    /**
     * Cliquei em "Learn more" do plano Gruppo na pagina inicial.
     */
    public void abrirPlanoGruppo() {
        clicar(botaoPlanoGruppo);
    }

    /**
     * Abri o plano Games as a Service atraves do link "API" do menu.
     */
    public void abrirGamesAsAService() {
        clicar(linkGamesAsAService);
    }

    /**
     * Devolve o titulo do separador do browser, quando este ja contem o texto esperado.
     *
     * @param esperado texto que o titulo deve conter
     * @return titulo da pagina atual
     */
    public String obterTituloSeparador(String esperado) {
        try {
            wait.until(ExpectedConditions.titleContains(esperado));
        } catch (TimeoutException e) {
            // Devolve o titulo atual para a asserção do teste mostrar a diferenca.
        }
        return driver.getTitle();
    }

    /**
     * Devolve o titulo principal (h1) da pagina aberta.
     *
     * @return texto do h1 da pagina atual
     */
    public String obterTitulo() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titulo)).getText().trim();
    }

    /**
     * Devolve o URL atual do browser.
     *
     * @return URL da pagina atualmente aberta
     */
    public String obterUrlAtual() {
        return driver.getCurrentUrl();
    }

    /**
     * Desce ate ao elemento, como faria um utilizador, e clica nele.
     *
     * @param localizador localizador do link ou botao
     */
    private void clicar(By localizador) {
        WebElement elemento = wait.until(ExpectedConditions.presenceOfElementLocated(localizador));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", elemento);
        pausaHumana(1000);
        wait.until(ExpectedConditions.elementToBeClickable(localizador)).click();
        pausaHumana(1500);
    }

    /**
     * Cookies aceites: clica no botao de consentimento se o banner estiver visivel.
     * Se o banner nao aparecer (visita repetida), segue normalmente.
     */
    private void aceitarCookiesSeVisivel() {
        try {
            WebDriverWait esperaCurta = new WebDriverWait(driver, Duration.ofSeconds(5));
            esperaCurta.until(ExpectedConditions.elementToBeClickable(botaoConsentirCookies)).click();
            esperaCurta.until(ExpectedConditions.invisibilityOfElementLocated(dialogoCookies));
        } catch (TimeoutException ignorada) {
            // O banner de cookies nao apareceu; nada a fazer.
        }
    }

    /**
     * Pausa para aproximar a execucao do ritmo de um utilizador humano.
     *
     * @param millis duracao da pausa em milissegundos
     */
    private void pausaHumana(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
