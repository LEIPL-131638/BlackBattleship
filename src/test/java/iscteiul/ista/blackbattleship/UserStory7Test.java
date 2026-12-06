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
 * Page Test Class (JUnit) para a US07: aceder à área de amigos e aos seus controlos.
 */
public class UserStory7Test {

    private WebDriver driver;
    private UserStory7 userStory7;

    /**
     * Inicializa o ChromeDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        userStory7 = new UserStory7(driver);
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
     * Abre a área de amigos e verifica a informação e os controlos apresentados.
     * Quando a plataforma exige autenticação, valida a mensagem correspondente.
     */
    @Test
    @DisplayName("US07 - Aceder à área de amigos e verificar os controlos disponíveis")
    public void testOpenFriendsArea() {
        userStory7.openFriendsPage();

        boolean authenticationRequired = userStory7.isAuthenticationRequiredMessageDisplayed();
        assertTrue(
                userStory7.getCurrentUrl().contains("/en/friends") || authenticationRequired,
                "A navegação deve abrir a área de amigos ou apresentar o requisito de autenticação"
        );
        assertFalse(userStory7.getBodyText().isBlank(), "A área de amigos deve apresentar conteúdo ou uma mensagem de acesso");
        assertTrue(
                userStory7.hasFriendsInformation() || authenticationRequired,
                "A página deve identificar a área de amigos ou indicar explicitamente que é necessário iniciar sessão"
        );
        assertTrue(
                userStory7.hasVisibleFriendsControls() || authenticationRequired,
                "A página deve disponibilizar controlos de interface ou indicar explicitamente que é necessário iniciar sessão"
        );
    }
}
