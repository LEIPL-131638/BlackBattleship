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
 * Page Test Class (JUnit) para a US08: aceder à funcionalidade de chat da plataforma.
 */
public class UserStory8Test {

    private WebDriver driver;
    private UserStory8 userStory8;

    /**
     * Inicializa o ChromeDriver e o Page Object antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(45));
        driver.manage().timeouts().implicitlyWait(Duration.ZERO);
        userStory8 = new UserStory8(driver);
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
     * Abre o chat e verifica a interface de mensagens ou o requisito de autenticação.
     */
    @Test
    @DisplayName("US08 - Aceder ao chat e verificar o campo de composição de mensagens")
    public void testOpenChatAndMessageComposer() {
        userStory8.openChatPage();

        boolean authenticationRequired = userStory8.isAuthenticationRequiredMessageDisplayed();
        assertTrue(
                userStory8.getCurrentUrl().contains("/en/chat") || authenticationRequired,
                "A navegação deve abrir o chat ou apresentar o requisito de autenticação"
        );
        assertFalse(userStory8.getBodyText().isBlank(), "A página de chat deve apresentar conteúdo ou uma mensagem de acesso");
        assertTrue(
                userStory8.hasChatInformation() || authenticationRequired,
                "A página deve identificar a funcionalidade de chat ou indicar explicitamente que é necessário iniciar sessão"
        );
        assertTrue(
                userStory8.hasVisibleMessageComposer() || authenticationRequired,
                "O campo de composição de mensagens deve estar acessível quando o chat não exige autenticação"
        );
    }
}
