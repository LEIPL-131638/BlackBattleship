package iscteiul.ista.blackbattleship;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Teste JUnit com Selenide para o cenário {@code UserStoryTest12}.
 */
public class UserStory12SelenideTest {

    private UserStory12Selenide page;

    /**
     * Configura o Selenide antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 15000;
        page = new UserStory12Selenide();
    }

    /**
     * Valida o carregamento do {@code changelog}, artigo {@code ranka} e portal de programadores.
     */
    @Test
    @DisplayName("Selenide - UserStoryTest12: Consultar changelog, blogue ranka e portal de programadores")
    public void testConsultChangelogBlogAndDevelopers() {
        page.openChangelogPage();
        assertTrue(page.getCurrentUrl().contains("changelog"));
        assertFalse(page.getMainHeadingText().isBlank());
        assertFalse(page.getBodyText().isBlank());

        page.openBlogRankaPage();
        assertTrue(page.getCurrentUrl().contains("ranka"));
        assertFalse(page.getMainHeadingText().isBlank());
        assertFalse(page.getBodyText().isBlank());

        page.openDevelopersPortal();
        assertTrue(page.getCurrentUrl().contains("developers.papergames.io"));
        assertFalse(page.getBodyText().isBlank());
    }
}
