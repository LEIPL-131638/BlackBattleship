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
 * Page Test Class (JUnit) para o cenário {@code UserStoryTest11} do ficheiro
 * {@code TestSuite_130501.side}: verificação da navegação para outros jogos do catálogo
 * (Xadrez, Damas e Connect 4).
 */
public class UserStory11Test {

    private WebDriver driver;
    private UserStory11 userStory11;

    /**
     * Prepara o {@link ChromeDriver} e o objeto de página {@link UserStory11}
     * antes de cada execução de teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory11 = new UserStory11(driver);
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
     * Executa os passos da US11 e valida que as páginas de Xadrez, Damas e Connect 4
     * carregam corretamente mantendo a consistência da aplicação.
     */
    @Test
    @DisplayName("UserStoryTest11 - Navegar para outros jogos do catálogo (Chess, Checkers, Connect 4)")
    public void testNavigateToOtherCatalogGames() {
        userStory11.openBattleshipPage();
        assertTrue(userStory11.getCurrentUrl().contains("battleship"));

        userStory11.openChessGame();
        assertTrue(
                userStory11.getCurrentUrl().contains("chess"),
                "O URL deve conter 'chess', mas foi: " + userStory11.getCurrentUrl()
        );
        assertFalse(userStory11.getPageTitle().isBlank(), "O título da página de Xadrez não deve estar vazio");
        assertFalse(userStory11.getBodyText().isBlank(), "A página de Xadrez deve apresentar conteúdo");

        userStory11.openCheckersGame();
        assertTrue(
                userStory11.getCurrentUrl().contains("checkers"),
                "O URL deve conter 'checkers', mas foi: " + userStory11.getCurrentUrl()
        );
        assertFalse(userStory11.getPageTitle().isBlank(), "O título da página de Damas não deve estar vazio");
        assertFalse(userStory11.getBodyText().isBlank(), "A página de Damas deve apresentar conteúdo");

        userStory11.openConnect4Game();
        assertTrue(
                userStory11.getCurrentUrl().contains("connect4"),
                "O URL deve conter 'connect4', mas foi: " + userStory11.getCurrentUrl()
        );
        assertFalse(userStory11.getPageTitle().isBlank(), "O título da página de Connect 4 não deve estar vazio");
        assertFalse(userStory11.getBodyText().isBlank(), "A página de Connect 4 deve apresentar conteúdo");
    }
}
