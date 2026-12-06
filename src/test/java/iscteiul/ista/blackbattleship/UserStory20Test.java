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
 * Page Test Class para a User Story 20 - Consultar planos de subscricao (Plus e Gruppo).
 * <p>
 * Criterio de aceitacao: as paginas de precos carregam corretamente com a descricao das
 * vantagens e valores de cada plano.
 */
public class UserStory20Test {

    private WebDriver driver;
    private UserStory20 userStory20;

    /**
     * Abre o Chrome com a dimensao 1920x1080 e a pagina inicial antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1920, 1080));
        userStory20 = new UserStory20(driver);
        userStory20.abrirPaginaInicial();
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
     * O link "Remove ads" do rodape abre a pagina do plano Plus.
     */
    @Test
    @DisplayName("US20 - Abrir o plano Plus")
    public void testPlanoPlus() {
        userStory20.abrirPlanoPlus();

        assertTrue(userStory20.obterUrlAtual().contains("/pricing/plus"),
                "Deveria estar na pagina do plano Plus.");
        assertEquals("The ads go away. For both of you.",
                userStory20.obterTituloSeparador("The ads go away"));
    }

    /**
     * O botao "Learn more" da pagina inicial abre a pagina do plano Gruppo.
     */
    @Test
    @DisplayName("US20 - Abrir o plano Gruppo")
    public void testPlanoGruppo() {
        userStory20.abrirPlanoGruppo();

        assertTrue(userStory20.obterUrlAtual().contains("/pricing/gruppo"),
                "Deveria estar na pagina do plano Gruppo.");
        assertEquals("Gruppo plan", userStory20.obterTituloSeparador("Gruppo"));
    }

    /**
     * O link "API" do menu abre a pagina do plano Games as a Service.
     */
    @Test
    @DisplayName("US20 - Abrir o plano Games as a Service")
    public void testGamesAsAService() {
        userStory20.abrirGamesAsAService();

        assertTrue(userStory20.obterUrlAtual().contains("/pricing/games-as-a-service"),
                "Deveria estar na pagina Games as a Service.");
        assertEquals("Games as a Service", userStory20.obterTitulo());
    }
}
