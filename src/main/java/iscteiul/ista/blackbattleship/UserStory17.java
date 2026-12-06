package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

/**
 * Page Object Class para a User Story 17 - Consultar moedas virtuais.
 * <p>
 * Como utilizador, quero aceder a seccao de moedas virtuais na loja do PaperGames.io,
 * para verificar os pacotes e precos disponiveis.
 * <p>
 * Esta classe concentra os localizadores (CSS e XPath) e as operacoes sobre as paginas
 * web, gravados no cenario UserStoryTest17 do ficheiro TestSuite_113183.side.
 */
public class UserStory17 {

    /** URL da pagina inicial do PaperGames.io em ingles. */
    private static final String BASE_URL = "https://papergames.io/en/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    /** Botao de consentimento do banner de cookies (so aparece na primeira visita). */
    private final By botaoConsentirCookies = By.cssSelector("button.fc-cta-consent");
    /** Dialogo do banner de cookies. */
    private final By dialogoCookies = By.cssSelector(".fc-dialog-content");
    /** Link "Shop" da barra lateral de navegacao. */
    private final By linkLoja = By.cssSelector("a.nav-link[href='/en/shop']");
    /** Link para a seccao de moedas virtuais dentro da loja. */
    private final By linkMoedas = By.xpath("//a[contains(@href,'/en/shop/virtual-coins')]");
    /** Cada um dos pacotes de moedas apresentados. */
    private final By pacotesMoedas = By.cssSelector("app-currency-product");
    /** Titulo (quantidade de moedas) do primeiro pacote. */
    private final By valorPrimeiroPacote = By.cssSelector("app-currency-product h4");

    /**
     * Construtor da Page Object Class.
     *
     * @param driver instancia do WebDriver usada para interagir com o browser
     */
    public UserStory17(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abertura da pagina inicial do PaperGames.
     * Aceita os cookies caso o banner apareca.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
        aceitarCookiesSeVisivel();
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
     * Abri a loja: clica no link "Shop" da barra lateral.
     */
    public void abrirLoja() {
        wait.until(ExpectedConditions.elementToBeClickable(linkLoja)).click();
        pausaHumana(1500);
    }

    /**
     * Abri a seccao de moedas virtuais e voltei ao topo da pagina.
     */
    public void abrirMoedasVirtuais() {
        wait.until(ExpectedConditions.elementToBeClickable(linkMoedas)).click();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0,0)");
        pausaHumana(1500);
    }

    /**
     * Verifiquei que os pacotes de moedas sao apresentados.
     *
     * @return numero de pacotes de moedas visiveis na pagina
     */
    public int contarPacotesMoedas() {
        List<WebElement> pacotes = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(pacotesMoedas));
        return pacotes.size();
    }

    /**
     * Confirmei o valor do primeiro pacote.
     *
     * @return texto com a quantidade de moedas do primeiro pacote (ex.: "10000")
     */
    public String obterValorPrimeiroPacote() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(valorPrimeiroPacote))
                .getText().trim();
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
