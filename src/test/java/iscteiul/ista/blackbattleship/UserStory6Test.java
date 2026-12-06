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
 * Page Test Class (JUnit) para a US06: consultar o histórico de partidas de Batalha Naval.
 */
public class UserStory6Test {

    private WebDriver driver;
    private UserStory6 userStory6;

    /**
     * Inicializa o ChromeDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        userStory6 = new UserStory6(driver);
    }

    /**
     * Encerra a sessão do browser após a execução do teste.
     */
    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * Abre o histórico filtrado para Batalha Naval e verifica o seu conteúdo.
     */
    @Test
    @DisplayName("US06 - Consultar o histórico de partidas de Batalha Naval")
    public void testOpenBattleshipMatchHistory() {
        userStory6.openBattleshipMatchHistory();

        assertTrue(
                userStory6.getCurrentUrl().contains("/en/match-history"),
                "O URL deve identificar o histórico de partidas, mas foi: " + userStory6.getCurrentUrl()
        );
        assertFalse(userStory6.getBodyText().isBlank(), "A página do histórico deve apresentar conteúdo");
        assertTrue(
                userStory6.hasMatchHistoryInformation() || userStory6.isAuthenticationRequiredMessageDisplayed(),
                "A página deve apresentar informação do histórico ou indicar explicitamente que é necessário iniciar sessão"
        );
    }
}
