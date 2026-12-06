package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;
import static com.codeborne.selenide.Selenide.open;

/**
 * Versão Selenide do cenário {@code UserStoryTest12}:
 * consultar o {@code changelog}, o artigo {@code ranka} no blogue
 * e o portal de documentação para programadores.
 */
public class UserStory12Selenide {

    private static final String CHANGELOG_URL = "https://papergames.io/en/changelog";
    private static final String BLOG_RANKA_URL = "https://papergames.io/en/blog/ranka";
    private static final String DEVELOPERS_URL = "https://developers.papergames.io/";

    private final SelenideElement pageBody = $("body");
    private final SelenideElement headingCss = $("h1, h2");
    private final SelenideElement headingXpath = $x("//h1 | //h2");

    private SelenideElement resolveElement(SelenideElement cssEl, SelenideElement xpathEl) {
        return cssEl.exists() ? cssEl.shouldBe(visible) : xpathEl.shouldBe(visible);
    }

    /**
     * Abre a página de novidades ({@code /en/changelog}).
     */
    public void openChangelogPage() {
        open(CHANGELOG_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Abre o artigo {@code ranka} no blogue.
     */
    public void openBlogRankaPage() {
        open(BLOG_RANKA_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1000);
    }

    /**
     * Abre o portal de documentação para programadores.
     */
    public void openDevelopersPortal() {
        open(DEVELOPERS_URL);
        pageBody.shouldBe(visible);
        Selenide.sleep(1200);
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
