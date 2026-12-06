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
 * Page Test Class (JUnit) para a US05: consultar a página de um torneio específico.
 */
public class UserStory5Test {

    private WebDriver driver;
    private UserStory5 userStory5;

    /**
     * Inicializa o ChromeDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        userStory5 = new UserStory5(driver);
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
     * Abre a ligação direta do torneio e verifica o carregamento da respetiva página.
     */
    @Test
    @DisplayName("US05 - Aceder à página de um torneio através de ligação direta")
    public void testOpenSpecificTournament() {
        userStory5.openTournamentPage();

        assertTrue(
                userStory5.getCurrentUrl().contains("/en/t/"),
                "O URL deve identificar uma página de torneio, mas foi: " + userStory5.getCurrentUrl()
        );
        assertFalse(userStory5.getBodyText().isBlank(), "A página do torneio deve apresentar conteúdo");
        assertTrue(
                userStory5.hasTournamentInformation() || userStory5.isAuthenticationRequiredMessageDisplayed(),
                "A página deve apresentar informação do torneio ou indicar explicitamente que é necessário iniciar sessão"
        );
    }
}
