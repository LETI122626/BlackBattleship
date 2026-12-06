package iscteiul.ista.blackbattleship.suite113183.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

/**
 * Configuracao comum da test suite Selenide 113183: browser, tempos de espera e
 * integracao com o Allure Report (passos e capturas de ecra de cada acao Selenide).
 */
public abstract class BaseSelenideTest {

    /**
     * Configura o Selenide e regista o listener do Allure antes dos testes.
     */
    @BeforeAll
    public static void configurar() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        Configuration.reportsFolder = "target/selenide-reports";
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false));
    }

    /**
     * Fecha o browser depois de cada teste, para os cenarios serem independentes.
     */
    @AfterEach
    public void fecharBrowser() {
        Selenide.closeWebDriver();
    }
}
