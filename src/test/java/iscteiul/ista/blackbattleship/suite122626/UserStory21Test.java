package iscteiul.ista.blackbattleship.suite122626;

import iscteiul.ista.blackbattleship.UserStory21;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para a User Story 21:
 * Valida o acesso à página de Changelog do PaperGames.io.
 */
public class UserStory21Test {

    private WebDriver driver;
    private UserStory21 userStory21;

    /**
     * Inicializa o WebDriver do Chrome e configura a janela antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1936, 1048));
        userStory21 = new UserStory21(driver);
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
     * Testa a navegação desde a página inicial até ao Changelog.
     */
    @Test
    public void testConsultarChangelog() {
        userStory21.abrirPaginaInicial();
        userStory21.abrirChangelog();

        assertTrue(userStory21.estaNoChangelog(),
                "O utilizador deveria estar na página de Changelog.");
    }
}