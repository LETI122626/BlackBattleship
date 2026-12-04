package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

/**
 * Page Object Class para a User Story 7:
 * Aceder aos guias de jogo a partir do menu principal do PaperGames.io e navegar na documentação.
 */
public class UserStory7 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://papergames.io/pt-br/";

    private final By consentCookiesButton = By.cssSelector("button.fc-cta-consent");
    private final By cookiesDialog = By.cssSelector(".fc-dialog-content");
    private final By guiasDeJogoMenuLink = By.xpath("//span[contains(.,'Guias de jogo')]");
    private final By gameGuidesLink = By.linkText("Game Guides");
    private final By menuCollapsibleButton = By.cssSelector(".menu__list-item-collapsible--active > .clean-btn");

    /**
     * Construtor da classe Page Object para a User Story 7.
     *
     * @param driver instância do WebDriver utilizada para interagir com o browser.
     */
    public UserStory7(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Abre a página inicial da plataforma PaperGames.io em português e aceita o banner de cookies caso surja.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
        aceitarCookiesSeVisivel();
        pausaHumana(1500);
    }

    /**
     * Aceita o diálogo de consentimento de cookies se este estiver visível.
     */
    private void aceitarCookiesSeVisivel() {
        try {
            WebDriverWait shortWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement botaoAceitar = shortWait.until(ExpectedConditions.elementToBeClickable(consentCookiesButton));
            botaoAceitar.click();
            shortWait.until(ExpectedConditions.invisibilityOfElementLocated(cookiesDialog));
        } catch (TimeoutException ignored) {
            // O banner de cookies não apareceu; segue normalmente.
        }
    }

    /**
     * Clica na opção "Guias de jogo" no menu lateral e muda o foco para o novo separador aberto.
     */
    public void abrirGuiasDeJogo() {
        String janelaOriginal = driver.getWindowHandle();
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(guiasDeJogoMenuLink));
        link.click();

        wait.until(ExpectedConditions.numberOfWindowsToBe(2));
        Set<String> janelas = driver.getWindowHandles();
        for (String janela : janelas) {
            if (!janela.equals(janelaOriginal)) {
                driver.switchTo().window(janela);
                break;
            }
        }
        pausaHumana(1500);
    }

    /**
     * Clica na ligação "Game Guides" e interage com o menu lateral da documentação.
     */
    public void navegarNosGuiasDeJogo() {
        WebElement linkGuias = wait.until(ExpectedConditions.elementToBeClickable(gameGuidesLink));
        linkGuias.click();
        pausaHumana(1000);

        WebElement botaoMenu = wait.until(ExpectedConditions.elementToBeClickable(menuCollapsibleButton));
        botaoMenu.click();
        pausaHumana(800);
        botaoMenu.click();
        pausaHumana(1000);
    }

    /**
     * Verifica se o URL atual corresponde à secção de documentação / guias de jogo.
     *
     * @return true se o URL contiver "game-guides" ou "docs", false caso contrário.
     */
    public boolean estaNosGuiasDeJogo() {
        String url = driver.getCurrentUrl().toLowerCase();
        return url.contains("game-guides") || url.contains("docs");
    }

    /**
     * Introduz uma pausa para aproximar a execução do ritmo de um utilizador humano.
     *
     * @param millis duração da pausa em milissegundos.
     */
    private void pausaHumana(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}