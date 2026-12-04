package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 19:
 * Aceder à loja do PaperGames.io e explorar a coleção de avatares ("Monstros").
 */
public class UserStory19 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL = "https://papergames.io/pt-br/";

    private final By consentCookiesButton = By.cssSelector("button.fc-cta-consent");
    private final By cookiesDialog = By.cssSelector(".fc-dialog-content");
    private final By lojaMenuLink = By.xpath("//span[contains(.,'Loja')]");
    private final By monstrosCategoriaImg = By.xpath("//img[@alt='Monstros']");

    /**
     * Construtor da classe Page Object para a User Story 19.
     *
     * @param driver instância do WebDriver utilizada para interagir com o browser.
     */
    public UserStory19(WebDriver driver) {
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
     * Clica na opção "Loja" no menu lateral.
     */
    public void abrirLoja() {
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(lojaMenuLink));
        link.click();
        pausaHumana(1500);
    }

    /**
     * Seleciona a categoria de avatares "Monstros" na loja.
     */
    public void selecionarCategoriaMonstros() {
        WebElement categoria = wait.until(ExpectedConditions.elementToBeClickable(monstrosCategoriaImg));
        categoria.click();
        pausaHumana(1500);
    }

    /**
     * Verifica se o URL atual corresponde à secção da loja / avatares.
     *
     * @return true se o URL contiver "shop", false caso contrário.
     */
    public boolean estaNaLoja() {
        return driver.getCurrentUrl().toLowerCase().contains("shop");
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
