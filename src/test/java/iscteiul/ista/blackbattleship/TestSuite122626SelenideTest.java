package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Description;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Suite de testes Selenide com relatórios Allure para as User Stories 4, 7, 19 e 21 (Aluno 122626).
 */
public class TestSuite122626SelenideTest {

    private PaperGamesSelenidePage page;

    /**
     * Configura o Selenide e regista o listener do Allure antes da execução dos testes.
     */
    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1936x1048";
        Configuration.timeout = 15000;
        SelenideLogger.addListener("allure", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /**
     * Inicializa o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        page = new PaperGamesSelenidePage();
    }

    /**
     * Fecha o browser após cada teste para garantir isolamento entre cenários.
     */
    @AfterEach
    public void tearDown() {
        Selenide.closeWebDriver();
    }

    @Test
    @DisplayName("User Story 4 - Criar sala privada de Batalha Naval")
    @Description("Valida o acesso à Batalha Naval, criação de sala privada e submissão do nickname de convidado.")
    public void testUserStory4CriarSalaPrivada() {
        page.abrirPaginaInicial();
        page.selecionarBatalhaNaval();
        page.clicarCriarSalaPrivada();
        page.introduzirNicknameESubmeter("jorge");

        assertTrue(page.estaNaPaginaBatalhaNaval(),
                "O utilizador deveria permanecer na página de Batalha Naval após criar a sala.");
    }

    @Test
    @DisplayName("User Story 7 - Consultar guias de jogo")
    @Description("Valida a abertura dos guias de jogo num novo separador e a interação com o menu da documentação.")
    public void testUserStory7ConsultarGuiasDeJogo() {
        page.abrirPaginaInicial();
        page.abrirGuiasDeJogo();
        page.navegarNosGuiasDeJogo();

        assertTrue(page.estaNosGuiasDeJogo(),
                "O utilizador deveria estar na página de guias de jogo.");
    }

    @Test
    @DisplayName("User Story 19 - Explorar avatares na loja")
    @Description("Valida o acesso à loja e a abertura da coleção de avatares 'Monstros'.")
    public void testUserStory19ExplorarAvataresNaLoja() {
        page.abrirPaginaInicial();
        page.abrirLoja();
        page.selecionarCategoriaMonstros();

        assertTrue(page.estaNaLoja(),
                "O utilizador deveria estar na secção da loja após selecionar a categoria de avatares.");
    }

    @Test
    @DisplayName("User Story 21 - Consultar o Changelog")
    @Description("Valida o acesso à página de registo de alterações (Changelog) da plataforma.")
    public void testUserStory21ConsultarChangelog() {
        page.abrirPaginaInicial();
        page.abrirChangelog();

        assertTrue(page.estaNoChangelog(),
                "O utilizador deveria estar na página de Changelog.");
    }
}