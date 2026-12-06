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
import static com.codeborne.selenide.Selenide.title;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitacao (Selenide) da User Story 20 - Consultar planos de subscricao.
 */
@Epic("Test suite Selenide 113183")
@Feature("Planos, Plataforma e Documentacao Legal")
@Story("US20 - Consultar planos de subscricao (Plus e Gruppo)")
public class UserStory20SelenideTest extends BaseSelenideTest {

    /**
     * O link "Remove ads" do rodape abre o plano Plus.
     */
    @Test
    @DisplayName("US20 - Abrir o plano Plus")
    @Description("A pagina do plano Plus carrega com a descricao das vantagens.")
    public void abrirPlanoPlus() {
        PaginaConteudoPage plus = PaginaInicialPage.abrir().abrirPlanoPlus();

        assertTrue(plus.url().contains("/pricing/plus"));
        plus.titulo().shouldHave(exactText("The ads go away. For both of you."));
    }

    /**
     * O botao "Learn more" abre o plano Gruppo.
     */
    @Test
    @DisplayName("US20 - Abrir o plano Gruppo")
    @Description("A pagina do plano Gruppo carrega com a descricao das vantagens.")
    public void abrirPlanoGruppo() {
        PaginaConteudoPage gruppo = PaginaInicialPage.abrir().abrirPlanoGruppo();

        assertTrue(gruppo.url().contains("/pricing/gruppo"));
        assertEquals("Gruppo plan", title());
    }

    /**
     * O link "API" do menu abre o plano Games as a Service.
     */
    @Test
    @DisplayName("US20 - Abrir o plano Games as a Service")
    @Description("A pagina Games as a Service carrega com o respetivo titulo.")
    public void abrirGamesAsAService() {
        PaginaConteudoPage gaas = PaginaInicialPage.abrir().abrirGamesAsAService();

        assertTrue(gaas.url().contains("/pricing/games-as-a-service"));
        gaas.titulo().shouldHave(exactText("Games as a Service"));
    }
}
