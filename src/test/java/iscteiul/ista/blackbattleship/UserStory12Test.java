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
 * Page Test Class (JUnit) para o cenário {@code UserStoryTest12} do ficheiro
 * {@code TestSuite_130501.side}: verificação do acesso ao {@code changelog},
 * ao artigo {@code ranka} no blogue e ao portal de programadores.
 */
public class UserStory12Test {

    private WebDriver driver;
    private UserStory12 userStory12;

    /**
     * Prepara o {@link ChromeDriver} e o objeto de página {@link UserStory12}
     * antes de cada execução de teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory12 = new UserStory12(driver);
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
     * Executa os passos da US12 e valida o carregamento legível do {@code changelog},
     * do artigo {@code ranka} no blogue e do portal de programadores.
     */
    @Test
    @DisplayName("UserStoryTest12 - Consultar changelog, blogue ranka e portal de programadores")
    public void testConsultChangelogBlogAndDevelopers() {
        userStory12.openChangelogPage();
        assertTrue(
                userStory12.getCurrentUrl().contains("changelog"),
                "O URL deve conter 'changelog', mas foi: " + userStory12.getCurrentUrl()
        );
        assertFalse(userStory12.getMainHeadingText().isBlank(), "O changelog deve apresentar cabeçalho");
        assertFalse(userStory12.getBodyText().isBlank(), "O changelog deve apresentar conteúdo");

        userStory12.openBlogRankaPage();
        assertTrue(
                userStory12.getCurrentUrl().contains("ranka"),
                "O URL deve conter 'ranka', mas foi: " + userStory12.getCurrentUrl()
        );
        assertFalse(userStory12.getMainHeadingText().isBlank(), "O artigo ranka deve apresentar cabeçalho");
        assertFalse(userStory12.getBodyText().isBlank(), "O artigo ranka deve apresentar conteúdo");

        userStory12.openDevelopersPortal();
        assertTrue(
                userStory12.getCurrentUrl().contains("developers.papergames.io"),
                "O URL deve conter 'developers.papergames.io', mas foi: " + userStory12.getCurrentUrl()
        );
        assertFalse(userStory12.getBodyText().isBlank(), "O portal de programadores deve apresentar conteúdo");
    }
}
