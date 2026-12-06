package iscteiul.ista.blackbattleship.suite113183.tests;

import iscteiul.ista.blackbattleship.suite113183.pages.PaginaConteudoPage;
import iscteiul.ista.blackbattleship.suite113183.pages.PaginaInicialPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.exactText;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitacao (Selenide) da User Story 22 - Navegar para outros jogos da plataforma.
 */
@Epic("Test suite Selenide 113183")
@Feature("Planos, Plataforma e Documentacao Legal")
@Story("US22 - Navegar para outros jogos da plataforma")
public class UserStory22SelenideTest extends BaseSelenideTest {

    /**
     * A miniatura do Connect 4 abre a pagina do jogo 4 em Linha.
     */
    @Test
    @DisplayName("US22 - Navegar para o Connect 4")
    @Description("A ligacao do Connect 4 redireciona para a pagina do jogo.")
    public void navegarConnect4() {
        verificarJogo("connect4", "Connect 4 Online");
    }

    /**
     * A miniatura do Chess abre a pagina do jogo de Xadrez.
     */
    @Test
    @DisplayName("US22 - Navegar para o Xadrez")
    @Description("A ligacao do Chess redireciona para a pagina do jogo.")
    public void navegarXadrez() {
        verificarJogo("chess", "Chess Online");
    }

    /**
     * A miniatura do Sudoku abre a pagina do jogo Sudoku.
     */
    @Test
    @DisplayName("US22 - Navegar para o Sudoku")
    @Description("A ligacao do Sudoku redireciona para a pagina do jogo.")
    public void navegarSudoku() {
        verificarJogo("sudoku", "Sudoku Online");
    }

    /**
     * Abre o jogo a partir da pagina inicial e verifica o URL e o titulo.
     *
     * @param caminho caminho do jogo no site
     * @param tituloEsperado titulo principal esperado na pagina do jogo
     */
    private void verificarJogo(String caminho, String tituloEsperado) {
        PaginaConteudoPage jogo = PaginaInicialPage.abrir().abrirJogo(caminho);

        assertTrue(jogo.url().contains("/" + caminho));
        jogo.titulo().shouldHave(exactText(tituloEsperado));
    }
}
