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
 * Page Test Class para a User Story 17 - Consultar moedas virtuais.
 * <p>
 * Criterio de aceitacao: sao apresentados os diferentes pacotes de moedas virtuais
 * e respetivos valores.
 */
public class UserStory17Test {

    private WebDriver driver;
    private UserStory17 userStory17;

    /**
     * Abre o Chrome com a dimensao 1920x1080 antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().setSize(new Dimension(1920, 1080));
        userStory17 = new UserStory17(driver);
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
     * Percorre pagina inicial, loja e moedas virtuais e verifica que os pacotes
     * sao apresentados, com o primeiro a valer 10000 moedas.
     */
    @Test
    @DisplayName("US17 - Consultar moedas virtuais")
    public void testConsultarMoedasVirtuais() {
        userStory17.abrirPaginaInicial();
        userStory17.abrirLoja();
        userStory17.abrirMoedasVirtuais();

        assertTrue(userStory17.obterUrlAtual().contains("/shop/virtual-coins"),
                "Deveria estar na pagina de moedas virtuais.");
        assertTrue(userStory17.contarPacotesMoedas() > 1,
                "Deveriam ser apresentados varios pacotes de moedas.");
        assertEquals("10000", userStory17.obterValorPrimeiroPacote(),
                "O primeiro pacote deveria ter 10000 moedas.");
    }
}
