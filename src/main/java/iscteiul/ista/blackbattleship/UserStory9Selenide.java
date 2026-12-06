package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Versão Selenide do cenário {@code UserStoryTest9}:
 * explorar a loja do PaperGames e as categorias de moedas virtuais, emojis e avatares.
 */
public class UserStory9Selenide {

    private static final String SHOP_URL = "https://papergames.io/en/shop";
    private static final String VIRTUAL_COINS_URL = "https://papergames.io/en/shop/virtual-coins";
    private static final String EMOJIS_URL = "https://papergames.io/en/shop/emojis";
    private static final String AVATARS_URL = "https://papergames.io/en/shop/avatars";

    private final SelenideElement pageBody = $("body");
    private final SelenideElement virtualCoinsLinkCss = $("a[href*='/en/shop/virtual-coins']");
    private final SelenideElement virtualCoinsLinkXpath = $x("//a[contains(@href, '/en/shop/virtual-coins')]");
    private final SelenideElement emojisLinkCss = $("a[href*='/en/shop/emojis']");
    private final SelenideElement emojisLinkXpath = $x("//a[contains(@href, '/en/shop/emojis')]");
    private final SelenideElement avatarsLinkCss = $("a[href*='/en/shop/avatars']");
    private final SelenideElement avatarsLinkXpath = $x("//a[contains(@href, '/en/shop/avatars')]");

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

    private void navigateToSection(SelenideElement cssEl, SelenideElement xpathEl, String fallbackUrl) {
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
     * Abre a página principal da loja.
     */
    public void openShopPage() {
        open(SHOP_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Navega para a secção de moedas virtuais.
     */
    public void openVirtualCoinsSection() {
        navigateToSection(virtualCoinsLinkCss, virtualCoinsLinkXpath, VIRTUAL_COINS_URL);
    }

    /**
     * Navega para a secção de emojis.
     */
    public void openEmojisSection() {
        navigateToSection(emojisLinkCss, emojisLinkXpath, EMOJIS_URL);
    }

    /**
     * Navega para a secção de avatares.
     */
    public void openAvatarsSection() {
        navigateToSection(avatarsLinkCss, avatarsLinkXpath, AVATARS_URL);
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
     * Devolve o texto visível da página atual.
     *
     * @return texto do corpo da página
     */
    public String getBodyText() {
        return pageBody.shouldBe(visible).getText();
    }
}
