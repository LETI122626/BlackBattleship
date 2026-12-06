package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class para a User Story 4:
 * Criar uma sala privada de Batalha Naval no PaperGames.io
 * e introduzir o nickname de convidado.
 */
public class UserStory4 {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private static final String BASE_URL =
            "https://papergames.io/pt-br/";

    private final By consentCookiesButton =
            By.cssSelector("button.fc-cta-consent");

    private final By cookiesDialog =
            By.cssSelector(".fc-dialog-content");

    private final By batalhaNavalMenuLink =
            By.xpath("//span[contains(.,'Batalha Naval')]");

    private final By jogarComAmigoButton =
            By.cssSelector(".w-100:nth-child(1) .flex-grow-1");

    private final By nicknameInput =
            By.cssSelector(".input-xl");

    private final By leaveRoomButton = By.xpath(
            "//button[normalize-space()='Leave room' or " +
                    "normalize-space()='Sair da sala']"
    );

    /**
     * Construtor da classe Page Object para a User Story 4.
     *
     * @param driver instância do WebDriver utilizada
     *               para interagir com o browser.
     */
    public UserStory4(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );
    }

    /**
     * Abre a página inicial e aceita os cookies.
     */
    public void abrirPaginaInicial() {
        driver.get(BASE_URL);
        aceitarCookiesSeVisivel();
        pausaHumana(1500);
    }

    /**
     * Aceita o diálogo de consentimento de cookies
     * caso esteja visível.
     */
    private void aceitarCookiesSeVisivel() {
        try {
            WebDriverWait shortWait = new WebDriverWait(
                    driver, Duration.ofSeconds(5)
            );

            WebElement botaoAceitar = shortWait.until(
                    ExpectedConditions.elementToBeClickable(
                            consentCookiesButton
                    )
            );

            botaoAceitar.click();

            shortWait.until(
                    ExpectedConditions.invisibilityOfElementLocated(
                            cookiesDialog
                    )
            );

        } catch (TimeoutException ignored) {
            // O banner não apareceu; segue normalmente.
        }
    }

    /**
     * Clica na opção Batalha Naval.
     */
    public void selecionarBatalhaNaval() {
        aceitarCookiesSeVisivel();

        WebElement link = wait.until(
                ExpectedConditions.elementToBeClickable(
                        batalhaNavalMenuLink
                )
        );

        link.click();
        pausaHumana(1500);
    }

    /**
     * Clica no botão para criar uma partida privada.
     */
    public void clicarCriarSalaPrivada() {
        WebElement botao = wait.until(
                ExpectedConditions.elementToBeClickable(
                        jogarComAmigoButton
                )
        );

        botao.click();
        pausaHumana(1500);
    }

    /**
     * Introduz o nickname e submete com ENTER.
     *
     * @param nickname nome do jogador.
     */
    public void introduzirNicknameESubmeter(String nickname) {
        WebElement campo = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        nicknameInput
                )
        );

        campo.clear();
        campo.sendKeys(nickname);
        pausaHumana(800);
        campo.sendKeys(Keys.ENTER);

        wait.until(
                ExpectedConditions.invisibilityOfElementLocated(
                        nicknameInput
                )
        );

        aceitarCookiesSeVisivel();
    }

    /**
     * Verifica se o URL corresponde à secção de Batalha Naval.
     *
     * @return true se o URL corresponder à secção.
     */
    public boolean estaNaPaginaBatalhaNaval() {
        String url = driver.getCurrentUrl().toLowerCase();

        return url.contains("batalha-naval")
                || url.contains("battleship");
    }

    /**
     * Verifica se o utilizador entrou numa sala de jogo.
     *
     * @return true se o botão de sair da sala estiver visível.
     */
    public boolean salaPrivadaCriada() {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            leaveRoomButton
                    )
            ).isDisplayed();

        } catch (TimeoutException e) {
            return false;
        }
    }

    /**
     * Introduz uma pausa durante a execução.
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