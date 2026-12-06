package iscteiul.ista.blackbattleship.suite122626;

import iscteiul.ista.blackbattleship.UserStory7;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para a User Story 7:
 * Valida o acesso e a navegação na secção de guias de jogo do PaperGames.io.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7;

    /**
     * Inicializa o WebDriver do Chrome e configura a janela antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1936, 1048));
        userStory7 = new UserStory7(driver);
    }

    /**
     * Encerra a sessão do browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Testa a abertura dos guias de jogo num novo separador e a interação com o menu de guias.
     */
    @Test
    public void testConsultarGuiasDeJogo() {
        userStory7.abrirPaginaInicial();
        userStory7.abrirGuiasDeJogo();
        userStory7.navegarNosGuiasDeJogo();

        assertTrue(userStory7.estaNosGuiasDeJogo(),
                "O utilizador deveria estar na página de guias de jogo.");
    }
}