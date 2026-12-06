package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import java.time.Duration;

import static com.codeborne.selenide.Condition.interactable;
import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selectors.byLinkText;
import static com.codeborne.selenide.Selectors.byXpath;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.switchTo;
import static com.codeborne.selenide.Selenide.webdriver;
import static com.codeborne.selenide.WebDriverConditions.urlContaining;

/**
 * Page Object Class em Selenide para as User Stories 4, 7, 19 e 21 na plataforma PaperGames.io.
 */
public class PaperGamesSelenidePage {

    private static final String BASE_URL = "https://papergames.io/pt-br/";

    private final SelenideElement consentCookiesButton = $("button.fc-cta-consent");
    private final SelenideElement batalhaNavalMenuLink = $(byXpath("//span[contains(.,'Batalha Naval')]"));
    private final SelenideElement jogarComAmigoButton = $(".w-100:nth-child(1) .flex-grow-1");
    private final SelenideElement nicknameInput = $("input.input-xl");

    private final SelenideElement guiasDeJogoMenuLink = $(byXpath("//span[contains(.,'Guias de jogo')]"));
    private final SelenideElement gameGuidesLink = $(byLinkText("Game Guides"));
    private final SelenideElement menuCollapsibleButton = $(".menu__list-item-collapsible--active > .clean-btn");

    private final SelenideElement lojaMenuLink = $(byXpath("//span[contains(.,'Loja')]"));
    private final SelenideElement monstrosCategoriaImg = $(byXpath("//img[@alt='Monstros']"));

    private final SelenideElement changelogLink = $(byLinkText("Changelog"));

    /**
     * Abre a página inicial do PaperGames.io e aceita o banner de cookies caso surja.
     */
    public void abrirPaginaInicial() {
        open(BASE_URL);
        aceitarCookiesSeVisivel();
    }

    /**
     * Espera brevemente pelo diálogo de consentimento de cookies e aceita-o se aparecer.
     */
    private void aceitarCookiesSeVisivel() {
        try {
            consentCookiesButton.shouldBe(visible, Duration.ofSeconds(4)).click();
        } catch (Throwable ignored) {
            // O banner não apareceu dentro do tempo limite; segue normalmente.
        }
    }

    // --- User Story 4 ---

    /**
     * Seleciona "Batalha Naval" no menu lateral.
     */
    public void selecionarBatalhaNaval() {
        batalhaNavalMenuLink.shouldBe(visible).click();
    }

    /**
     * Clica no botão para criar uma sala privada / jogar com um amigo.
     */
    public void clicarCriarSalaPrivada() {
        aceitarCookiesSeVisivel();
        jogarComAmigoButton.shouldBe(visible, interactable).click();
    }

    /**
     * Introduz o nickname de convidado e submete com ENTER.
     *
     * @param nickname nome de jogador a utilizar.
     */
    public void introduzirNicknameESubmeter(String nickname) {
        nicknameInput.shouldBe(visible, interactable).click();
        nicknameInput.setValue(nickname).pressEnter();
    }

    /**
     * Verifica se o URL atual corresponde à secção de Batalha Naval.
     *
     * @return true se o URL contiver "batalha-naval" ou "battleship".
     */
    public boolean estaNaPaginaBatalhaNaval() {
        String url = WebDriverRunner.url().toLowerCase();
        return url.contains("batalha-naval") || url.contains("battleship");
    }

    // --- User Story 7 ---

    /**
     * Abre os "Guias de jogo" e muda o foco para o novo separador.
     */
    public void abrirGuiasDeJogo() {
        guiasDeJogoMenuLink.shouldBe(visible).click();
        switchTo().window(1);
    }

    /**
     * Navega na secção "Game Guides" e interage com o menu lateral da documentação.
     */
    public void navegarNosGuiasDeJogo() {
        gameGuidesLink.shouldBe(visible).click();
        menuCollapsibleButton.shouldBe(visible).click();
        menuCollapsibleButton.shouldBe(visible).click();
    }

    /**
     * Verifica se o URL atual corresponde à documentação de guias de jogo.
     *
     * @return true se o URL contiver "game-guides" ou "docs".
     */
    public boolean estaNosGuiasDeJogo() {
        String url = WebDriverRunner.url().toLowerCase();
        return url.contains("game-guides") || url.contains("docs");
    }

    // --- User Story 19 ---

    /**
     * Abre a secção "Loja" no menu lateral.
     */
    public void abrirLoja() {
        lojaMenuLink.shouldBe(visible).click();
    }

    /**
     * Seleciona a categoria de avatares "Monstros".
     */
    public void selecionarCategoriaMonstros() {
        monstrosCategoriaImg.shouldBe(visible).click();
    }

    /**
     * Verifica se o URL atual corresponde à loja.
     *
     * @return true se o URL contiver "shop".
     */
    public boolean estaNaLoja() {
        webdriver().shouldHave(urlContaining("shop"));
        return WebDriverRunner.url().toLowerCase().contains("shop");
    }

    // --- User Story 21 ---

    /**
     * Abre a página "Changelog" no menu lateral.
     */
    public void abrirChangelog() {
        changelogLink.shouldBe(visible, interactable).click();
    }

    /**
     * Espera pela navegação e verifica se o URL atual corresponde ao Changelog.
     *
     * @return true se o URL contiver "changelog".
     */
    public boolean estaNoChangelog() {
        webdriver().shouldHave(urlContaining("changelog"));
        return WebDriverRunner.url().toLowerCase().contains("changelog");
    }
}