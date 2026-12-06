package iscteiul.ista.blackbattleship.suite122626;

import iscteiul.ista.blackbattleship.UserStory19;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;


import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para a User Story 19:
 * Valida o acesso à loja do PaperGames.io e a exploração da categoria de avatares "Monstros".
 */
public class UserStory19Test {

    private WebDriver driver;
    private UserStory19 userStory19;

    /**
     * Inicializa o WebDriver do Chrome e configura a janela antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1936, 1048));
        userStory19 = new UserStory19(driver);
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
     * Testa a navegação até à loja e a abertura da coleção de avatares "Monstros".
     */
    @Test
    public void testExplorarAvataresNaLoja() {
        userStory19.abrirPaginaInicial();
        userStory19.abrirLoja();
        userStory19.selecionarCategoriaMonstros();

        assertTrue(userStory19.estaNaLoja(),
                "O utilizador deveria estar na secção da loja após selecionar a categoria de avatares.");
    }
}