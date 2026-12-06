package iscteiul.ista.blackbattleship.plataforma.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.plataforma.pages.PlataformaPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Testes Selenide (POM + Page Factory) para as histórias US09 a US12
 * da test suite {@code plataforma} (Loja, Planos, Catálogo de Jogos e Documentação).
 */
@Feature("Test Suite Plataforma: Loja, Planos, Catálogo e Documentação (Selenide)")
public class PlataformaTest {

    private PlataformaPage plataformaPage;

    /**
     * Configura o Selenide e o listener do Allure antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        SelenideLogger.addListener(
                "AllureSelenide",
                new AllureSelenide().screenshots(true).savePageSource(false)
        );
        plataformaPage = new PlataformaPage();
    }

    /**
     * Remove o listener do Allure após cada teste.
     */
    @AfterEach
    public void tearDown() {
        SelenideLogger.removeListener("AllureSelenide");
    }

    /**
     * US09: Explorar a loja e as categorias de moedas virtuais, emojis e avatares.
     */
    @Test
    @Story("US09 - Explorar a loja e itens cosméticos/moedas virtuais")
    @DisplayName("US09 - Navegação na loja (/en/shop, virtual-coins, emojis e avatars)")
    public void testUS09() {
        plataformaPage = plataformaPage.openShop();
        assertTrue(plataformaPage.getCurrentUrl().contains("/en/shop"));
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openVirtualCoins();
        assertTrue(plataformaPage.getCurrentUrl().contains("virtual-coins"));
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openEmojis();
        assertTrue(plataformaPage.getCurrentUrl().contains("emojis"));
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openAvatars();
        assertTrue(plataformaPage.getCurrentUrl().contains("avatars"));
        assertFalse(plataformaPage.getBodyText().isBlank());
    }

    /**
     * US10: Consultar planos e modalidades de subscrição/serviços.
     */
    @Test
    @Story("US10 - Consultar planos e modalidades de subscrição/serviços")
    @DisplayName("US10 - Consultar páginas Gruppo, Plus e Games as a Service")
    public void testUS10() {
        plataformaPage = plataformaPage.openPricingGruppo();
        assertTrue(plataformaPage.getCurrentUrl().contains("gruppo"));
        assertFalse(plataformaPage.getMainHeadingText().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openPricingPlus();
        assertTrue(plataformaPage.getCurrentUrl().contains("plus"));
        assertFalse(plataformaPage.getMainHeadingText().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openPricingGamesAsAService();
        assertTrue(plataformaPage.getCurrentUrl().contains("games-as-a-service"));
        assertFalse(plataformaPage.getMainHeadingText().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());
    }

    /**
     * US11: Navegar para outros jogos do catálogo a partir da Batalha Naval.
     */
    @Test
    @Story("US11 - Navegar para outros jogos do catálogo")
    @DisplayName("US11 - Navegar de Batalha Naval para Chess, Checkers e Connect 4")
    public void testUS11() {
        plataformaPage = plataformaPage.openBattleship();
        assertTrue(plataformaPage.getCurrentUrl().contains("battleship"));

        plataformaPage = plataformaPage.openChess();
        assertTrue(plataformaPage.getCurrentUrl().contains("chess"));
        assertFalse(plataformaPage.getPageTitle().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openCheckers();
        assertTrue(plataformaPage.getCurrentUrl().contains("checkers"));
        assertFalse(plataformaPage.getPageTitle().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openConnect4();
        assertTrue(plataformaPage.getCurrentUrl().contains("connect4"));
        assertFalse(plataformaPage.getPageTitle().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());
    }

    /**
     * US12: Consultar novidades (changelog), blogue e documentação para programadores.
     */
    @Test
    @Story("US12 - Consultar novidades (changelog), blogue e documentação para programadores")
    @DisplayName("US12 - Consultar /en/changelog, /en/blog/ranka e developers.papergames.io")
    public void testUS12() {
        plataformaPage = plataformaPage.openChangelog();
        assertTrue(plataformaPage.getCurrentUrl().contains("changelog"));
        assertFalse(plataformaPage.getMainHeadingText().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openBlogRanka();
        assertTrue(plataformaPage.getCurrentUrl().contains("ranka"));
        assertFalse(plataformaPage.getMainHeadingText().isBlank());
        assertFalse(plataformaPage.getBodyText().isBlank());

        plataformaPage = plataformaPage.openDevelopersPortal();
        assertTrue(plataformaPage.getCurrentUrl().contains("developers.papergames.io"));
        assertFalse(plataformaPage.getBodyText().isBlank());
    }
}
