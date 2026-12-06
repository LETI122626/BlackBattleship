package iscteiul.ista.blackbattleship.suite113183.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.sleep;

/**
 * Tratamento do banner de consentimento de cookies do PaperGames.io.
 * <p>
 * O banner aparece com atraso e so em algumas visitas, podendo tapar os links da pagina.
 * Por isso e verificado antes de cada clique, sem fazer o teste falhar quando nao aparece.
 */
public final class Cookies {

    /** Botao "Consent" do banner de cookies. */
    private static final String BOTAO_CONSENTIR = "button.fc-cta-consent";

    private Cookies() {
    }

    /**
     * Espera ate {@code maxMillis} pelo banner e, se aparecer, aceita os cookies.
     *
     * @param maxMillis tempo maximo de espera pelo banner, em milissegundos
     */
    public static void aceitarSeVisivel(long maxMillis) {
        SelenideElement botao = $(BOTAO_CONSENTIR);
        for (long esperado = 0; esperado <= maxMillis; esperado += 500) {
            if (botao.isDisplayed()) {
                botao.click();
                sleep(1000);
                return;
            }
            sleep(500);
        }
    }

    /**
     * Aceita os cookies se o banner estiver visivel neste momento (sem esperar).
     */
    public static void aceitarSeVisivel() {
        aceitarSeVisivel(0);
    }
}
