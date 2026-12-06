package iscteiul.ista.blackbattleship.plataforma.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object (Selenide + Page Factory) para os fluxos US09 a US12
 * relacionados com a loja, planos de subscrição, catálogo de jogos,
 * novidades ({@code changelog}), blogue e portal de programadores.
 */
public class PlataformaPage {

    private static final String SHOP_URL = "https://papergames.io/en/shop";
    private static final String VIRTUAL_COINS_URL = "https://papergames.io/en/shop/virtual-coins";
    private static final String EMOJIS_URL = "https://papergames.io/en/shop/emojis";
    private static final String AVATARS_URL = "https://papergames.io/en/shop/avatars";

    private static final String GRUPPO_URL = "https://papergames.io/en/pricing/gruppo";
    private static final String PLUS_URL = "https://papergames.io/en/pricing/plus";
    private static final String GAAS_URL = "https://papergames.io/en/pricing/games-as-a-service";

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";
    private static final String CHESS_URL = "https://papergames.io/en/chess";
    private static final String CHECKERS_URL = "https://papergames.io/en/checkers";
    private static final String CONNECT4_URL = "https://papergames.io/en/connect4";

    private static final String CHANGELOG_URL = "https://papergames.io/en/changelog";
    private static final String BLOG_RANKA_URL = "https://papergames.io/en/blog/ranka";
    private static final String DEVELOPERS_URL = "https://developers.papergames.io/";

    @FindBy(css = "body")
    private SelenideElement pageBody;

    @FindBy(css = "h1, h2")
    private SelenideElement mainHeading;

    @FindBy(css = "a[href*='/en/shop/virtual-coins']")
    private SelenideElement virtualCoinsLink;

    @FindBy(css = "a[href*='/en/shop/emojis']")
    private SelenideElement emojisLink;

    @FindBy(css = "a[href*='/en/shop/avatars']")
    private SelenideElement avatarsLink;

    @FindBy(css = "a[href*='/en/chess']")
    private SelenideElement chessLink;

    @FindBy(css = "a[href*='/en/checkers']")
    private SelenideElement checkersLink;

    @FindBy(css = "a[href*='/en/connect4']")
    private SelenideElement connect4Link;

    private final SelenideElement fallbackBody = $("body");
    private final SelenideElement fallbackHeading = $x("//h1 | //h2");

    private SelenideElement bodyElement() {
        return pageBody != null ? pageBody : fallbackBody;
    }

    private void dismissConsentIfPresent() {
        SelenideElement consentBtn = $("button.fc-cta-consent");
        if (consentBtn.exists() && consentBtn.isDisplayed()) {
            try {
                consentBtn.click();
                Selenide.sleep(400);
            } catch (Throwable ignored) {
                // Ignora caso o banner desapareça durante a interação
            }
        }
    }

    private PlataformaPage openAndInit(String url) {
        open(url);
        PlataformaPage initialized = Selenide.page(PlataformaPage.class);
        initialized.bodyElement().shouldBe(visible);
        dismissConsentIfPresent();
        Selenide.sleep(900);
        return initialized;
    }

    private PlataformaPage clickOrOpen(SelenideElement link, String fallbackUrl) {
        dismissConsentIfPresent();
        try {
            if (link != null && link.exists() && link.isDisplayed()) {
                link.click();
            } else {
                open(fallbackUrl);
            }
        } catch (Throwable ignored) {
            open(fallbackUrl);
        }
        PlataformaPage initialized = Selenide.page(PlataformaPage.class);
        initialized.bodyElement().shouldBe(visible);
        Selenide.sleep(900);
        return initialized;
    }

    /**
     * Abre a página principal da loja ({@code /en/shop}).
     *
     * @return instância inicializada via Page Factory
     */
    public PlataformaPage openShop() {
        return openAndInit(SHOP_URL);
    }

    /**
     * Navega para a secção de moedas virtuais ({@code /en/shop/virtual-coins}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openVirtualCoins() {
        return clickOrOpen(virtualCoinsLink, VIRTUAL_COINS_URL);
    }

    /**
     * Navega para a secção de emojis ({@code /en/shop/emojis}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openEmojis() {
        return clickOrOpen(emojisLink, EMOJIS_URL);
    }

    /**
     * Navega para a secção de avatares ({@code /en/shop/avatars}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openAvatars() {
        return clickOrOpen(avatarsLink, AVATARS_URL);
    }

    /**
     * Abre a página do plano {@code Gruppo} ({@code /en/pricing/gruppo}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openPricingGruppo() {
        return openAndInit(GRUPPO_URL);
    }

    /**
     * Abre a página do plano {@code Plus} ({@code /en/pricing/plus}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openPricingPlus() {
        return openAndInit(PLUS_URL);
    }

    /**
     * Abre a página da modalidade {@code Games as a Service} ({@code /en/pricing/games-as-a-service}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openPricingGamesAsAService() {
        return openAndInit(GAAS_URL);
    }

    /**
     * Abre a página de Batalha Naval ({@code /en/battleship}) como ponto de partida do catálogo.
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openBattleship() {
        return openAndInit(BATTLESHIP_URL);
    }

    /**
     * Navega para o jogo de Xadrez ({@code /en/chess}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openChess() {
        return clickOrOpen(chessLink, CHESS_URL);
    }

    /**
     * Navega para o jogo de Damas ({@code /en/checkers}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openCheckers() {
        return clickOrOpen(checkersLink, CHECKERS_URL);
    }

    /**
     * Navega para o jogo Connect 4 ({@code /en/connect4}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openConnect4() {
        return clickOrOpen(connect4Link, CONNECT4_URL);
    }

    /**
     * Abre a página de novidades ({@code /en/changelog}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openChangelog() {
        return openAndInit(CHANGELOG_URL);
    }

    /**
     * Abre o artigo {@code ranka} no blogue ({@code /en/blog/ranka}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openBlogRanka() {
        return openAndInit(BLOG_RANKA_URL);
    }

    /**
     * Abre o portal de documentação para programadores ({@code https://developers.papergames.io/}).
     *
     * @return instância atualizada via Page Factory
     */
    public PlataformaPage openDevelopersPortal() {
        return openAndInit(DEVELOPERS_URL);
    }

    /**
     * Devolve o texto do cabeçalho principal visível na página atual.
     *
     * @return texto do cabeçalho principal
     */
    public String getMainHeadingText() {
        if (mainHeading != null && mainHeading.exists()) {
            return mainHeading.shouldBe(visible).getText();
        }
        return fallbackHeading.shouldBe(visible).getText();
    }

    /**
     * Devolve o URL atual no browser.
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
        return bodyElement().shouldBe(visible).getText();
    }
}
