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
 * Page Object Class para a User Story 22 - Navegar para outros jogos da plataforma.
 * <p>
 * Como utilizador, quero navegar a partir da pagina inicial para outros jogos disponiveis
 * (como 4 em Linha, Xadrez ou Sudoku), para alternar de jogo na mesma plataforma.
 * <p>
 * Esta classe concentra os localizadores (CSS) e as operacoes sobre as paginas web,
 * gravados no cenario UserStoryTest22 do ficheiro TestSuite_113183.side.
 */
public class UserStory22 {

    /** URL da pagina inicial do PaperGames.io em ingles. */
    private static final String BASE_URL = "https://papergames.io/en/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botao de consentimento do banner de cookies (so aparece na primeira visita). */
    private final By botaoConsentirCookies = By.cssSelector("button.fc-cta-consent");
    /** Dialogo do banner de cookies. */
    private final By dialogoCookies = By.cssSelector(".fc-dialog-content");
    /** Miniatura do jogo Connect 4 (4 em Linha) na pagina inicial. */
    private final By miniaturaConnect4 = By.cssSelector(".game-item a[href='/en/connect4']");
    /** Miniatura do jogo Chess (Xadrez) na pagina inicial. */
    private final By miniaturaXadrez = By.cssSelector(".game-item a[href='/en/chess']");
    /** Miniatura do jogo Sudoku na pagina inicial. */
    private final By miniaturaSudoku = By.cssSelector(".game-item a[href='/en/sudoku']");
    /** Titulo principal da pagina aberta. */
    private final By titulo = By.cssSelector("h1");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instancia do WebDriver usada para interagir com o browser
     */
    public UserStory22(WebDriver driver) {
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
     * Cliquei no jogo Connect 4 na pagina inicial.
     */
    public void abrirConnect4() {
        clicar(miniaturaConnect4);
    }

    /**
     * Cliquei no jogo Chess na pagina inicial.
     */
    public void abrirXadrez() {
        clicar(miniaturaXadrez);
    }

    /**
     * Cliquei no jogo Sudoku na pagina inicial.
     */
    public void abrirSudoku() {
        clicar(miniaturaSudoku);
    }

    /**
     * Confirmei que abriu a pagina do jogo.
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
     * Desce ate ao elemento, como faria um utilizador, e clica nele.
     *
     * @param localizador localizador da miniatura do jogo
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
