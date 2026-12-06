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
 * Page Object Class para a User Story 23 - Consultar politicas legais e de moderacao.
 * <p>
 * Como utilizador, quero consultar a Politica de Privacidade, os Termos e Condicoes e a
 * Politica de Moderacao de Conteudos, para conhecer as regras de utilizacao e protecao
 * de dados da plataforma.
 * <p>
 * Esta classe concentra os localizadores (CSS e XPath) e as operacoes sobre as paginas
 * web, gravados no cenario UserStoryTest23 do ficheiro TestSuite_113183.side.
 */
public class UserStory23 {

    /** URL da pagina inicial do PaperGames.io em ingles. */
    private static final String BASE_URL = "https://papergames.io/en/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botao de consentimento do banner de cookies (so aparece na primeira visita). */
    private final By botaoConsentirCookies = By.cssSelector("button.fc-cta-consent");
    /** Dialogo do banner de cookies. */
    private final By dialogoCookies = By.cssSelector(".fc-dialog-content");
    /** Link do rodape para a Politica de Privacidade. */
    private final By linkPrivacidade = By.xpath("//a[@href='/en/blog/privacy-policy']");
    /** Link do rodape para os Termos e Condicoes. */
    private final By linkTermos = By.xpath("//a[@href='/en/blog/terms-conditions']");
    /** Link do rodape para a Politica de Moderacao de Conteudos. */
    private final By linkModeracao = By.xpath("//a[@href='/en/blog/content-moderation-policy']");
    /** Titulo principal da pagina aberta. */
    private final By titulo = By.cssSelector("h1");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instancia do WebDriver usada para interagir com o browser
     */
    public UserStory23(WebDriver driver) {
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
     * Abri a Politica de Privacidade no rodape.
     */
    public void abrirPoliticaPrivacidade() {
        clicarLinkRodape(linkPrivacidade);
    }

    /**
     * Abri os Termos e Condicoes no rodape.
     */
    public void abrirTermosCondicoes() {
        clicarLinkRodape(linkTermos);
    }

    /**
     * Abri a Politica de Moderacao de Conteudos no rodape.
     */
    public void abrirPoliticaModeracao() {
        clicarLinkRodape(linkModeracao);
    }

    /**
     * Confirmei o titulo da pagina aberta.
     *
     * @return texto do titulo principal (h1) da pagina atual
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
     * Desce ate ao link do rodape, como faria um utilizador, e clica nele.
     *
     * @param link localizador do link no rodape
     */
    private void clicarLinkRodape(By link) {
        WebElement elemento = wait.until(ExpectedConditions.presenceOfElementLocated(link));
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", elemento);
        pausaHumana(1000);
        wait.until(ExpectedConditions.elementToBeClickable(link)).click();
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
