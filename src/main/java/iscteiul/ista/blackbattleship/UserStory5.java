package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class para a US05: aceder à página de um torneio específico através de uma ligação direta.
 */
public class UserStory5 extends AbstractPaperGamesPage {

    private static final String DEFAULT_TOURNAMENT_URL = "https://papergames.io/en/t/H_hQkKxUb";
    private static final By TOURNAMENT_HEADING = By.cssSelector("h1, h2, [role='heading']");
    private static final By TOURNAMENT_LINKS = By.cssSelector("a[href*='/en/t/']");

    /**
     * Inicializa o Page Object da página de torneio.
     *
     * @param driver instância ativa de WebDriver
     */
    public UserStory5(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre o torneio de exemplo indicado no Product Backlog.
     * Pode ser substituído por uma ligação válida através da propriedade
     * {@code -Dblackbattleship.tournament.url}.
     */
    public void openTournamentPage() {
        String tournamentUrl = System.getProperty(
                "blackbattleship.tournament.url",
                DEFAULT_TOURNAMENT_URL
        );
        openUrl(tournamentUrl);
    }

    /**
     * Verifica se a página apresenta um cabeçalho visível.
     *
     * @return {@code true} quando existe um cabeçalho visível
     */
    public boolean hasTournamentHeading() {
        return isElementVisible(TOURNAMENT_HEADING);
    }

    /**
     * Verifica se a página apresenta informação relacionada com um torneio.
     *
     * @return {@code true} quando são encontrados elementos textuais de contexto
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
        ) || isElementVisible(TOURNAMENT_LINKS);
    }
}
