package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit com Selenide para o cenário {@code UserStoryTest11}.
 */
public class UserStory11SelenideTest {

    private UserStory11Selenide page;

    /**
     * Configura o Selenide antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        page = new UserStory11Selenide();
    }

    /**
     * Valida a navegação para Xadrez, Damas e Connect 4 a partir da Batalha Naval.
     */
    @Test
    @DisplayName("Selenide - UserStoryTest11: Navegar para outros jogos do catálogo")
    public void testNavigateToOtherCatalogGames() {
        page.openBattleshipPage();
        assertTrue(page.getCurrentUrl().contains("battleship"));

        page.openChessGame();
        assertTrue(page.getCurrentUrl().contains("chess"));
        assertFalse(page.getPageTitle().isBlank());
        assertFalse(page.getBodyText().isBlank());

        page.openCheckersGame();
        assertTrue(page.getCurrentUrl().contains("checkers"));
        assertFalse(page.getPageTitle().isBlank());
        assertFalse(page.getBodyText().isBlank());

        page.openConnect4Game();
        assertTrue(page.getCurrentUrl().contains("connect4"));
        assertFalse(page.getPageTitle().isBlank());
        assertFalse(page.getBodyText().isBlank());
    }
}
