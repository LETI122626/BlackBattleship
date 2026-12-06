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
 * Testes de aceitacao (Selenide) da User Story 23 - Consultar politicas legais e de moderacao.
 */
@Epic("Test suite Selenide 113183")
@Feature("Planos, Plataforma e Documentacao Legal")
@Story("US23 - Consultar politicas legais e de moderacao")
public class UserStory23SelenideTest extends BaseSelenideTest {

    /**
     * O link "Privacy" do rodape abre a Politica de Privacidade.
     */
    @Test
    @DisplayName("US23 - Abrir a Politica de Privacidade")
    @Description("A ligacao abre a Politica de Privacidade com o texto legal.")
    public void abrirPoliticaPrivacidade() {
        PaginaConteudoPage pagina = PaginaInicialPage.abrir().abrirPoliticaPrivacidade();

        assertTrue(pagina.url().contains("/blog/privacy-policy"));
        pagina.titulo().shouldHave(exactText("Privacy Policy"));
    }

    /**
     * O link "Terms & conditions" do rodape abre os Termos e Condicoes.
     */
    @Test
    @DisplayName("US23 - Abrir os Termos e Condicoes")
    @Description("A ligacao abre os Termos e Condicoes com o texto legal.")
    public void abrirTermosCondicoes() {
        PaginaConteudoPage pagina = PaginaInicialPage.abrir().abrirTermosCondicoes();

        assertTrue(pagina.url().contains("/blog/terms-conditions"));
        pagina.titulo().shouldHave(exactText("Terms and Conditions"));
    }

    /**
     * O link "Content moderation" do rodape abre a Politica de Moderacao de Conteudos.
     */
    @Test
    @DisplayName("US23 - Abrir a Politica de Moderacao de Conteudos")
    @Description("A ligacao abre a Politica de Moderacao de Conteudos com o texto legal.")
    public void abrirPoliticaModeracao() {
        PaginaConteudoPage pagina = PaginaInicialPage.abrir().abrirPoliticaModeracao();

        assertTrue(pagina.url().contains("/blog/content-moderation-policy"));
        pagina.titulo().shouldHave(exactText("Content Moderation Policy"));
    }
}
