package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class para a User Story 22 - Navegar para outros jogos da plataforma.
 * <p>
 * Criterio de aceitacao: as ligacoes dos restantes jogos redirecionam corretamente para
 * as respetivas paginas de jogo.
 */
public class UserStory22Test {

    private WebDriver driver;
    private UserStory22 userStory22;

    /**
     * Abre o Chrome com a dimensao 1920x1080 e a pagina inicial antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1920, 1080));
        userStory22 = new UserStory22(driver);
        userStory22.abrirPaginaInicial();
    }

    /**
     * Fecha o browser depois de cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * A miniatura do Connect 4 abre a pagina do jogo 4 em Linha.
     */
    @Test
    @DisplayName("US22 - Navegar para o Connect 4")
    public void testNavegarConnect4() {
        userStory22.abrirConnect4();

        assertTrue(userStory22.obterUrlAtual().contains("/connect4"),
                "Deveria estar na pagina do Connect 4.");
        assertEquals("Connect 4 Online", userStory22.obterTitulo());
    }

    /**
     * A miniatura do Chess abre a pagina do jogo de Xadrez.
     */
    @Test
    @DisplayName("US22 - Navegar para o Xadrez")
    public void testNavegarXadrez() {
        userStory22.abrirXadrez();

        assertTrue(userStory22.obterUrlAtual().contains("/chess"),
                "Deveria estar na pagina do Xadrez.");
        assertEquals("Chess Online", userStory22.obterTitulo());
    }

    /**
     * A miniatura do Sudoku abre a pagina do jogo Sudoku.
     */
    @Test
    @DisplayName("US22 - Navegar para o Sudoku")
    public void testNavegarSudoku() {
        userStory22.abrirSudoku();

        assertTrue(userStory22.obterUrlAtual().contains("/sudoku"),
                "Deveria estar na pagina do Sudoku.");
        assertEquals("Sudoku Online", userStory22.obterTitulo());
    }
}
