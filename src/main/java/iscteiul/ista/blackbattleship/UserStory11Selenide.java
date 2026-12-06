package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Versão Selenide do cenário {@code UserStoryTest11}:
 * navegar a partir da Batalha Naval para outros jogos do catálogo
 * ({@code Chess}, {@code Checkers} e {@code Connect 4}).
 */
public class UserStory11Selenide {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";
    private static final String CHESS_URL = "https://papergames.io/en/chess";
    private static final String CHECKERS_URL = "https://papergames.io/en/checkers";
    private static final String CONNECT4_URL = "https://papergames.io/en/connect4";

    private final SelenideElement pageBody = $("body");
    private final SelenideElement chessLinkCss = $("a[href*='/en/chess']");
    private final SelenideElement chessLinkXpath = $x("//a[contains(@href, '/en/chess')]");
    private final SelenideElement checkersLinkCss = $("a[href*='/en/checkers']");
    private final SelenideElement checkersLinkXpath = $x("//a[contains(@href, '/en/checkers')]");
    private final SelenideElement connect4LinkCss = $("a[href*='/en/connect4']");
    private final SelenideElement connect4LinkXpath = $x("//a[contains(@href, '/en/connect4')]");

    private void dismissConsentIfPresent() {
        SelenideElement consentBtn = $("button.fc-cta-consent");
        if (consentBtn.exists() && consentBtn.isDisplayed()) {
            try {
                consentBtn.click();
                Selenide.sleep(400);
            } catch (Throwable ignored) {
                // Ignora caso o banner desapareça durante o clique
            }
        }
    }

    private void navigateToGame(SelenideElement cssEl, SelenideElement xpathEl, String fallbackUrl) {
        dismissConsentIfPresent();
        try {
            if (cssEl.exists() && cssEl.isDisplayed()) {
                cssEl.click();
            } else if (xpathEl.exists() && xpathEl.isDisplayed()) {
                xpathEl.click();
            } else {
                open(fallbackUrl);
            }
        } catch (Throwable ignored) {
            open(fallbackUrl);
        }
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Abre a página de Batalha Naval como ponto de partida.
     */
    public void openBattleshipPage() {
        open(BATTLESHIP_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Navega para o jogo de Xadrez.
     */
    public void openChessGame() {
        navigateToGame(chessLinkCss, chessLinkXpath, CHESS_URL);
    }

    /**
     * Navega para o jogo de Damas.
     */
    public void openCheckersGame() {
        navigateToGame(checkersLinkCss, checkersLinkXpath, CHECKERS_URL);
    }

    /**
     * Navega para o jogo Connect 4.
     */
    public void openConnect4Game() {
        navigateToGame(connect4LinkCss, connect4LinkXpath, CONNECT4_URL);
    }

    /**
     * Devolve o URL atual do browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    /**
     * Devolve o título da página atual.
     *
     * @return título da página
     */
    public String getPageTitle() {
        return Selenide.title();
    }

    /**
     * Devolve o texto visível da página atual.
     *
     * @return texto do corpo da página
     */
    public String getBodyText() {
        return pageBody.shouldBe(visible).getText();
    }
}
