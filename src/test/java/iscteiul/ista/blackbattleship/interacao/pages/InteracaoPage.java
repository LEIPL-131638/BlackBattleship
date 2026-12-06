package iscteiul.ista.blackbattleship.interacao.pages;

import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.WebDriverRunner;
import org.openqa.selenium.support.FindBy;

import java.util.Locale;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

/**
 * Page Object Selenide + Page Factory para as User Stories US05 a US08:
 * torneios, histórico de partidas, amigos e chat.
 */
public class InteracaoPage {

    private static final String DEFAULT_TOURNAMENT_URL = "https://papergames.io/en/t/H_hQkKxUb";
    private static final String MATCH_HISTORY_URL =
            "https://papergames.io/en/match-history?gameType=Battleships";
    private static final String FRIENDS_URL = "https://papergames.io/en/friends";
    private static final String CHAT_URL = "https://papergames.io/en/chat";

    @FindBy(css = "body")
    private SelenideElement pageBody;

    @FindBy(css = "h1, h2, [role='heading']")
    private SelenideElement pageHeading;

    @FindBy(css = "a[href*='/en/t/']")
    private SelenideElement tournamentLink;

    @FindBy(css = "textarea[placeholder*='message' i], input[placeholder*='message' i], "
            + "input[aria-label*='message' i], [contenteditable='true'][data-placeholder*='message' i]")
    private SelenideElement messageComposer;

    /**
     * Abre a página de um torneio específico usando o endereço de exemplo do Product Backlog.
     * A propriedade {@code blackbattleship.tournament.url} permite indicar outra ligação válida.
     *
     * @return Page Object inicializado através de Page Factory
     */
    public InteracaoPage openTournamentPage() {
        String tournamentUrl = System.getProperty(
                "blackbattleship.tournament.url",
                DEFAULT_TOURNAMENT_URL
        );
        return openAndInitialize(tournamentUrl);
    }

    /**
     * Abre o histórico de partidas filtrado para Batalha Naval.
     *
     * @return Page Object inicializado através de Page Factory
     */
    public InteracaoPage openMatchHistory() {
        return openAndInitialize(MATCH_HISTORY_URL);
    }

    /**
     * Abre a área de amigos.
     *
     * @return Page Object inicializado através de Page Factory
     */
    public InteracaoPage openFriends() {
        return openAndInitialize(FRIENDS_URL);
    }

    /**
     * Abre a página de chat.
     *
     * @return Page Object inicializado através de Page Factory
     */
    public InteracaoPage openChat() {
        return openAndInitialize(CHAT_URL);
    }

    /**
     * Abre o endereço solicitado e volta a inicializar os elementos anotados com {@link FindBy}.
     *
     * @param url endereço completo da página
     * @return Page Object inicializado através de Page Factory
     */
    private InteracaoPage openAndInitialize(String url) {
        open(url);
        InteracaoPage initialized = Selenide.page(InteracaoPage.class);
        initialized.bodyElement().shouldBe(visible);
        return initialized;
    }

    /**
     * Devolve o elemento que representa o corpo da página.
     *
     * @return elemento body
     */
    private SelenideElement bodyElement() {
        return pageBody != null ? pageBody : $("body");
    }

    /**
     * Obtém o URL atual do browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return WebDriverRunner.url();
    }

    /**
     * Obtém o texto visível do corpo da página.
     *
     * @return texto da página
     */
    public String getBodyText() {
        return bodyElement().shouldBe(visible).getText().trim();
    }

    /**
     * Obtém o texto do cabeçalho principal quando este está visível.
     *
     * @return texto do cabeçalho ou cadeia vazia
     */
    public String getMainHeadingText() {
        if (pageHeading != null && pageHeading.exists() && pageHeading.isDisplayed()) {
            return pageHeading.getText().trim();
        }
        return "";
    }

    /**
     * Verifica se o URL atual corresponde ao segmento indicado.
     *
     * @param route segmento esperado no URL
     * @return {@code true} quando o URL contém o segmento
     */
    public boolean isOnRoute(String route) {
        return getCurrentUrl().contains(route);
    }

    /**
     * Normaliza texto para facilitar a comparação de mensagens,
     * ignorando diferenças entre espaços, hífenes e pontuação.
     *
     * @param text texto original
     * @return texto normalizado
     */
    private String normalizeText(String text) {
        if (text == null) {
            return "";
        }

        return text.toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", " ")
                .trim();
    }

    /**
     * Verifica se o corpo da página contém pelo menos uma das expressões indicadas.
     *
     * @param phrases expressões a procurar
     * @return true quando uma das expressões está presente
     */
    public boolean bodyContainsAny(String... phrases) {
        String normalizedBodyText = normalizeText(getBodyText());

        for (String phrase : phrases) {
            if (normalizedBodyText.contains(normalizeText(phrase))) {
                return true;
            }
        }

        return false;
    }

    /**
     * Deteta uma mensagem explícita de que a funcionalidade exige autenticação.
     *
     * @return true quando a página explica que é necessário iniciar sessão
     */
    public boolean isAuthenticationRequiredMessageDisplayed() {
        return bodyContainsAny(
                "you are not authenticated",
                "not authenticated",
                "please sign in",
                "please log in",
                "you need to sign in",
                "you need to log in",
                "sign in to access",
                "sign in to view",
                "sign in to use",
                "sign in into your account",
                "log in to access",
                "log in to view",
                "you must be logged in",
                "login required",
                "authentication required",
                "create an account to"
        );
    }

    /**
     * Verifica se a página apresenta informação sobre um torneio.
     *
     * @return {@code true} quando existe texto ou ligação de contexto de torneio
     */
    public boolean hasTournamentInformation() {
        return bodyContainsAny(
                "tournament",
                "participants",
                "leaderboard",
                "standings",
                "bracket",
                "round robin",
                "single elimination",
                "double elimination"
        ) || (tournamentLink != null && tournamentLink.exists() && tournamentLink.isDisplayed());
    }

    /**
     * Verifica se a página apresenta informação sobre o histórico de partidas.
     *
     * @return {@code true} quando existe conteúdo característico do histórico
     */
    public boolean hasMatchHistoryInformation() {
        return bodyContainsAny(
                "match history",
                "history",
                "matches",
                "match",
                "no games",
                "no matches",
                "recent matches",
                "games played",
                "replays"
        );
    }

    /**
     * Verifica se a página apresenta informação sobre amigos e pedidos de amizade.
     *
     * @return {@code true} quando existe conteúdo característico da área de amigos
     */
    public boolean hasFriendsInformation() {
        return bodyContainsAny(
                "friends",
                "friend",
                "friend request",
                "add friend",
                "no friends",
                "blocked players"
        );
    }

    /**
     * Verifica se a página apresenta informação relativa a chat ou mensagens.
     *
     * @return {@code true} quando existe conteúdo característico do chat
     */
    public boolean hasChatInformation() {
        return bodyContainsAny("chat", "message", "messages", "inbox", "conversation");
    }

    /**
     * Verifica se existe um campo visível para escrever uma mensagem.
     *
     * @return {@code true} quando o campo de composição de mensagem está visível
     */
    public boolean hasVisibleMessageComposer() {
        return messageComposer != null && messageComposer.exists() && messageComposer.isDisplayed();
    }
}
