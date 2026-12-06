package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit com Selenide para o cenário {@code UserStoryTest9}.
 */
public class UserStory9SelenideTest {

    private UserStory9Selenide page;

    /**
     * Configura o Selenide antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        page = new UserStory9Selenide();
    }

    /**
     * Valida a navegação na loja e nas secções de moedas virtuais, emojis e avatares.
     */
    @Test
    @DisplayName("Selenide - UserStoryTest9: Explorar loja, moedas virtuais, emojis e avatares")
    public void testExploreShopAndCategories() {
        page.openShopPage();
        assertTrue(page.getCurrentUrl().contains("/en/shop"));
        assertFalse(page.getBodyText().isBlank());

        page.openVirtualCoinsSection();
        assertTrue(page.getCurrentUrl().contains("virtual-coins"));
        assertFalse(page.getBodyText().isBlank());

        page.openEmojisSection();
        assertTrue(page.getCurrentUrl().contains("emojis"));
        assertFalse(page.getBodyText().isBlank());

        page.openAvatarsSection();
        assertTrue(page.getCurrentUrl().contains("avatars"));
        assertFalse(page.getBodyText().isBlank());
    }
}
