package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit com Selenide para o cenário {@code UserStoryTest10}.
 */
public class UserStory10SelenideTest {

    private UserStory10Selenide page;

    /**
     * Configura o Selenide antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        page = new UserStory10Selenide();
    }

    /**
     * Valida o carregamento dos planos {@code Gruppo}, {@code Plus} e {@code Games as a Service}.
     */
    @Test
    @DisplayName("Selenide - UserStoryTest10: Consultar planos Gruppo, Plus e Games as a Service")
    public void testConsultPricingPlans() {
        page.openGruppoPricingPage();
        assertTrue(page.getCurrentUrl().contains("gruppo"));
        assertFalse(page.getMainHeadingText().isBlank());
        assertFalse(page.getBodyText().isBlank());

        page.openPlusPricingPage();
        assertTrue(page.getCurrentUrl().contains("plus"));
        assertFalse(page.getMainHeadingText().isBlank());
        assertFalse(page.getBodyText().isBlank());

        page.openGamesAsAServicePricingPage();
        assertTrue(page.getCurrentUrl().contains("games-as-a-service"));
        assertFalse(page.getMainHeadingText().isBlank());
        assertFalse(page.getBodyText().isBlank());
    }
}
