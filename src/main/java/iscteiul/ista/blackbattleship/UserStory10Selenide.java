package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Versão Selenide do cenário {@code UserStoryTest10}:
 * consultar os planos {@code Gruppo}, {@code Plus} e {@code Games as a Service}.
 */
public class UserStory10Selenide {

    private static final String GRUPPO_URL = "https://papergames.io/en/pricing/gruppo";
    private static final String PLUS_URL = "https://papergames.io/en/pricing/plus";
    private static final String GAAS_URL = "https://papergames.io/en/pricing/games-as-a-service";

    private final SelenideElement pageBody = $("body");
    private final SelenideElement headingCss = $("h1, h2");
    private final SelenideElement headingXpath = $x("//h1 | //h2");

    private SelenideElement resolveElement(SelenideElement cssEl, SelenideElement xpathEl) {
        return cssEl.exists() ? cssEl.shouldBe(visible) : xpathEl.shouldBe(visible);
    }

    /**
     * Abre a página do plano {@code Gruppo}.
     */
    public void openGruppoPricingPage() {
        open(GRUPPO_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Abre a página do plano {@code Plus}.
     */
    public void openPlusPricingPage() {
        open(PLUS_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Abre a página da modalidade {@code Games as a Service}.
     */
    public void openGamesAsAServicePricingPage() {
        open(GAAS_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Devolve o texto do cabeçalho principal visível na página atual.
     *
     * @return texto do cabeçalho
     */
    public String getMainHeadingText() {
        return resolveElement(headingCss, headingXpath).getText();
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
