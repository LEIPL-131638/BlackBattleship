package iscteiul.ista.blackbattleship;

import org.openqa.selenium.WebDriver;

/**
 * Page Object Class para a US06: consultar o histórico de partidas de Batalha Naval.
 */
public class UserStory6 extends AbstractPaperGamesPage {

    private static final String MATCH_HISTORY_URL =
            "https://papergames.io/en/match-history?gameType=Battleships";

    /**
     * Inicializa o Page Object do histórico de partidas.
     *
     * @param driver instância ativa de WebDriver
     */
    public UserStory6(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre o histórico de partidas filtrado para Batalha Naval.
     */
    public void openBattleshipMatchHistory() {
        openUrl(MATCH_HISTORY_URL);
    }

    /**
     * Verifica se a página apresenta conteúdo relacionado com o histórico de partidas.
     *
     * @return {@code true} quando são encontrados termos característicos do histórico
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
}
