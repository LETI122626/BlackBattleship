package iscteiul.ista.blackbattleship.suite122626;

import iscteiul.ista.blackbattleship.UserStory4;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Classe de testes JUnit para a User Story 4:
 * Valida a navegação até à Batalha Naval
 * e a criação de sala privada com nickname.
 */
public class UserStory4Test {

    private WebDriver driver;
    private UserStory4 userStory4;

    /**
     * Inicializa o WebDriver do Chrome e configura
     * a janela antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();

        driver.manage().window().setSize(
                new Dimension(1936, 1048)
        );

        userStory4 = new UserStory4(driver);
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
     * Testa o fluxo completo de acesso à Batalha Naval
     * e criação de sala privada com o nickname "jorge".
     */
    @Test
    public void testCriarSalaPrivadaBatalhaNaval() {

        userStory4.abrirPaginaInicial();

        userStory4.selecionarBatalhaNaval();

        userStory4.clicarCriarSalaPrivada();

        userStory4.introduzirNicknameESubmeter("jorge");

        assertTrue(
                userStory4.salaPrivadaCriada(),
                "A sala privada de Batalha Naval deveria ser criada."
        );
    }
}