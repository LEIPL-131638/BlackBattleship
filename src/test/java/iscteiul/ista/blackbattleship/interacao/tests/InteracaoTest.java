package iscteiul.ista.blackbattleship.interacao.tests;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Feature;
import io.qameta.allure.Story;
import io.qameta.allure.selenide.AllureSelenide;
import iscteiul.ista.blackbattleship.interacao.pages.InteracaoPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Test Suite Selenide para as User Stories US05 a US08.
 * Usa Page Object Model, Page Factory e integração com Allure Report.
 */
@Feature("Test Suite Interação: Torneios, Histórico, Amigos e Chat")
public class InteracaoTest {

    private static final String ALLURE_LISTENER = "AllureSelenide";

    private InteracaoPage interacaoPage;

    /**
     * Configura o browser Selenide e o listener de evidências Allure antes de cada teste.
     */
    @BeforeEach
    public void setUp() {
        Configuration.browser = "chrome";
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 20000;
        Configuration.pageLoadTimeout = 45000;

        SelenideLogger.addListener(
                ALLURE_LISTENER,
                new AllureSelenide().screenshots(true).savePageSource(false)
        );
        interacaoPage = new InteracaoPage();
    }

    /**
     * Remove o listener Allure e fecha o browser após cada teste.
     */
    @AfterEach
    public void tearDown() {
        SelenideLogger.removeListener(ALLURE_LISTENER);
        Selenide.closeWebDriver();
    }

    /**
     * US05: abre a página de um torneio específico através de uma ligação direta.
     */
    @Test
    @Story("US05 - Aceder à página de um torneio específico")
    @DisplayName("US05 - Consultar um torneio através de ligação direta")
    public void testUS05OpenSpecificTournament() {
        interacaoPage = interacaoPage.openTournamentPage();

        assertTrue(interacaoPage.isOnRoute("/en/t/"), "O URL deve identificar uma página de torneio");
        assertFalse(interacaoPage.getBodyText().isBlank(), "A página do torneio deve apresentar conteúdo");
        assertTrue(
                interacaoPage.hasTournamentInformation()
                        || interacaoPage.isAuthenticationRequiredMessageDisplayed(),
                "A página deve apresentar informação do torneio ou indicar que é necessário iniciar sessão"
        );
    }

    /**
     * US06: abre o histórico de partidas filtrado para Batalha Naval.
     */
    @Test
    @Story("US06 - Consultar o histórico de partidas de Batalha Naval")
    @DisplayName("US06 - Consultar o histórico de partidas")
    public void testUS06OpenMatchHistory() {
        interacaoPage = interacaoPage.openMatchHistory();

        assertTrue(interacaoPage.isOnRoute("/en/match-history"), "O URL deve identificar o histórico de partidas");
        assertFalse(interacaoPage.getBodyText().isBlank(), "A página do histórico deve apresentar conteúdo");
        assertTrue(
                interacaoPage.hasMatchHistoryInformation()
                        || interacaoPage.isAuthenticationRequiredMessageDisplayed(),
                "A página deve apresentar informação do histórico ou indicar que é necessário iniciar sessão"
        );
    }

    /**
     * US07: abre a área de amigos e verifica a informação e os controlos de interface.
     */
    @Test
    @Story("US07 - Gerir a lista de amigos")
    @DisplayName("US07 - Aceder à área de amigos")
    public void testUS07OpenFriendsArea() {
        interacaoPage = interacaoPage.openFriends();
        boolean authenticationRequired = interacaoPage.isAuthenticationRequiredMessageDisplayed();

        assertTrue(
                interacaoPage.isOnRoute("/en/friends") || authenticationRequired,
                "A navegação deve abrir a área de amigos ou apresentar o requisito de autenticação"
        );
        assertFalse(interacaoPage.getBodyText().isBlank(), "A área de amigos deve apresentar conteúdo ou uma mensagem de acesso");
        assertTrue(
                interacaoPage.hasFriendsInformation() || authenticationRequired,
                "A página deve identificar a área de amigos ou indicar que é necessário iniciar sessão"
        );
    }

    /**
     * US08: abre o chat e verifica o campo de mensagens ou o requisito de autenticação.
     */
    @Test
    @Story("US08 - Utilizar o chat da plataforma")
    @DisplayName("US08 - Aceder ao chat e verificar o campo de composição")
    public void testUS08OpenChat() {
        interacaoPage = interacaoPage.openChat();
        boolean authenticationRequired = interacaoPage.isAuthenticationRequiredMessageDisplayed();

        assertTrue(
                interacaoPage.isOnRoute("/en/chat") || authenticationRequired,
                "A navegação deve abrir o chat ou apresentar o requisito de autenticação"
        );
        assertFalse(interacaoPage.getBodyText().isBlank(), "A página de chat deve apresentar conteúdo ou uma mensagem de acesso");
        assertTrue(
                interacaoPage.hasChatInformation() || authenticationRequired,
                "A página deve identificar a funcionalidade de chat ou indicar que é necessário iniciar sessão"
        );
        assertTrue(
                interacaoPage.hasVisibleMessageComposer() || authenticationRequired,
                "O campo de composição deve estar visível quando o chat não exige autenticação"
        );
    }
}
