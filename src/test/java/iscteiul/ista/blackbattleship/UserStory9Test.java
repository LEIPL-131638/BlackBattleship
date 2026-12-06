package iscteiul.ista.blackbattleship;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Page Test Class (JUnit) para o cenário {@code UserStoryTest9} do ficheiro
 * {@code TestSuite_130501.side}: verificação da navegação na loja e categorias
 * de moedas virtuais, emojis e avatares.
 */
public class UserStory9Test {

    private WebDriver driver;
    private UserStory9 userStory9;

    /**
     * Prepara o {@link ChromeDriver} e o objeto de página {@link UserStory9}
     * antes de cada execução de teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory9 = new UserStory9(driver);
    }

    /**
     * Fecha o browser e encerra a sessão do WebDriver após cada teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Executa os passos da US09 e valida o carregamento da loja e das secções
     * de moedas virtuais, emojis e avatares.
     */
    @Test
    @DisplayName("UserStoryTest9 - Explorar loja, moedas virtuais, emojis e avatares")
    public void testExploreShopAndCategories() {
        userStory9.openShopPage();
        assertTrue(
                userStory9.getCurrentUrl().contains("/en/shop"),
                "O URL deve conter '/en/shop', mas foi: " + userStory9.getCurrentUrl()
        );
        assertFalse(userStory9.getBodyText().isBlank(), "A página da loja deve apresentar conteúdo");

        userStory9.openVirtualCoinsSection();
        assertTrue(
                userStory9.getCurrentUrl().contains("virtual-coins"),
                "O URL deve conter 'virtual-coins', mas foi: " + userStory9.getCurrentUrl()
        );
        assertFalse(userStory9.getBodyText().isBlank(), "A secção de moedas virtuais deve apresentar conteúdo");

        userStory9.openEmojisSection();
        assertTrue(
                userStory9.getCurrentUrl().contains("emojis"),
                "O URL deve conter 'emojis', mas foi: " + userStory9.getCurrentUrl()
        );
        assertFalse(userStory9.getBodyText().isBlank(), "A secção de emojis deve apresentar conteúdo");

        userStory9.openAvatarsSection();
        assertTrue(
                userStory9.getCurrentUrl().contains("avatars"),
                "O URL deve conter 'avatars', mas foi: " + userStory9.getCurrentUrl()
        );
        assertFalse(userStory9.getBodyText().isBlank(), "A secção de avatares deve apresentar conteúdo");
    }
}
