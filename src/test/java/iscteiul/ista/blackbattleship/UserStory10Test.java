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
 * Page Test Class (JUnit) para o cenário {@code UserStoryTest10} do ficheiro
 * {@code TestSuite_130501.side}: verificação das páginas de planos e subscrições
 * ({@code Gruppo}, {@code Plus} e {@code Games as a Service}).
 */
public class UserStory10Test {

    private WebDriver driver;
    private UserStory10 userStory10;

    /**
     * Prepara o {@link ChromeDriver} e o objeto de página {@link UserStory10}
     * antes de cada execução de teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        userStory10 = new UserStory10(driver);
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
     * Executa os passos da US10 e valida o carregamento das páginas de planos
     * {@code Gruppo}, {@code Plus} e {@code Games as a Service}.
     */
    @Test
    @DisplayName("UserStoryTest10 - Consultar planos Gruppo, Plus e Games as a Service")
    public void testConsultPricingPlans() {
        userStory10.openGruppoPricingPage();
        assertTrue(
                userStory10.getCurrentUrl().contains("gruppo"),
                "O URL deve conter 'gruppo', mas foi: " + userStory10.getCurrentUrl()
        );
        assertFalse(userStory10.getMainHeadingText().isBlank(), "A página Gruppo deve apresentar cabeçalho");
        assertFalse(userStory10.getBodyText().isBlank(), "A página Gruppo deve apresentar conteúdo");

        userStory10.openPlusPricingPage();
        assertTrue(
                userStory10.getCurrentUrl().contains("plus"),
                "O URL deve conter 'plus', mas foi: " + userStory10.getCurrentUrl()
        );
        assertFalse(userStory10.getMainHeadingText().isBlank(), "A página Plus deve apresentar cabeçalho");
        assertFalse(userStory10.getBodyText().isBlank(), "A página Plus deve apresentar conteúdo");

        userStory10.openGamesAsAServicePricingPage();
        assertTrue(
                userStory10.getCurrentUrl().contains("games-as-a-service"),
                "O URL deve conter 'games-as-a-service', mas foi: " + userStory10.getCurrentUrl()
        );
        assertFalse(userStory10.getMainHeadingText().isBlank(), "A página Games as a Service deve apresentar cabeçalho");
        assertFalse(userStory10.getBodyText().isBlank(), "A página Games as a Service deve apresentar conteúdo");
    }
}
