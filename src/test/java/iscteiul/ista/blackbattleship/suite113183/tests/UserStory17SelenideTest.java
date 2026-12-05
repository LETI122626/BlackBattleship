package iscteiul.ista.blackbattleship.suite113183.tests;

import iscteiul.ista.blackbattleship.suite113183.pages.MoedasVirtuaisPage;
import iscteiul.ista.blackbattleship.suite113183.pages.PaginaInicialPage;
import io.qameta.allure.Description;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.exactText;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes de aceitacao (Selenide) da User Story 17 - Consultar moedas virtuais.
 */
@Epic("Test suite Selenide 113183")
@Feature("Loja e Personalizacao")
@Story("US17 - Consultar moedas virtuais")
public class UserStory17SelenideTest extends BaseSelenideTest {

    /**
     * Pagina inicial, loja e moedas virtuais: verifica os pacotes e o valor do primeiro.
     */
    @Test
    @DisplayName("US17 - Consultar pacotes de moedas virtuais")
    @Description("Sao apresentados os diferentes pacotes de moedas virtuais e respetivos valores.")
    public void consultarMoedasVirtuais() {
        MoedasVirtuaisPage moedas = PaginaInicialPage.abrir()
                .abrirLoja()
                .abrirMoedasVirtuais();

        assertTrue(moedas.url().contains("/shop/virtual-coins"));
        moedas.pacotes().shouldHave(sizeGreaterThan(1));
        moedas.valorPrimeiroPacote().shouldHave(exactText("10000"));
    }
}
