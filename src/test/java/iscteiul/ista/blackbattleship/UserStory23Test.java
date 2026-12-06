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
 * Page Test Class para a User Story 23 - Consultar politicas legais e de moderacao.
 * <p>
 * Criterio de aceitacao: cada ligacao abre o documento respetivo com o texto legal completo.
 */
public class UserStory23Test {

    private WebDriver driver;
    private UserStory23 userStory23;

    /**
     * Abre o Chrome com a dimensao 1920x1080 e a pagina inicial antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1920, 1080));
        userStory23 = new UserStory23(driver);
        userStory23.abrirPaginaInicial();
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
     * O link "Privacy" do rodape abre a Politica de Privacidade.
     */
    @Test
    @DisplayName("US23 - Abrir a Politica de Privacidade")
    public void testPoliticaPrivacidade() {
        userStory23.abrirPoliticaPrivacidade();

        assertTrue(userStory23.obterUrlAtual().contains("/blog/privacy-policy"),
                "Deveria estar na pagina da Politica de Privacidade.");
        assertEquals("Privacy Policy", userStory23.obterTitulo());
    }

    /**
     * O link "Terms & conditions" do rodape abre os Termos e Condicoes.
     */
    @Test
    @DisplayName("US23 - Abrir os Termos e Condicoes")
    public void testTermosCondicoes() {
        userStory23.abrirTermosCondicoes();

        assertTrue(userStory23.obterUrlAtual().contains("/blog/terms-conditions"),
                "Deveria estar na pagina dos Termos e Condicoes.");
        assertEquals("Terms and Conditions", userStory23.obterTitulo());
    }

    /**
     * O link "Content moderation" do rodape abre a Politica de Moderacao de Conteudos.
     */
    @Test
    @DisplayName("US23 - Abrir a Politica de Moderacao de Conteudos")
    public void testPoliticaModeracao() {
        userStory23.abrirPoliticaModeracao();

        assertTrue(userStory23.obterUrlAtual().contains("/blog/content-moderation-policy"),
                "Deveria estar na pagina da Politica de Moderacao de Conteudos.");
        assertEquals("Content Moderation Policy", userStory23.obterTitulo());
    }
}
