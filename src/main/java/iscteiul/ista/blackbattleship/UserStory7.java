package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class para a US07: aceder à área de amigos e aos controlos de gestão da lista.
 */
public class UserStory7 extends AbstractPaperGamesPage {

    private static final String FRIENDS_URL = "https://papergames.io/en/friends";
    private static final By FRIENDS_CONTROLS = By.cssSelector(
            "button[aria-label*='friend' i], a[href*='/friends'], "
                    + "input[placeholder*='friend' i], [data-testid*='friend']"
    );

    /**
     * Inicializa o Page Object da área de amigos.
     *
     * @param driver instância ativa de WebDriver
     */
    public UserStory7(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre a área de amigos.
     */
    public void openFriendsPage() {
        openUrl(FRIENDS_URL);
    }

    /**
     * Verifica se a página apresenta informação relativa a amigos ou pedidos de amizade.
     *
     * @return {@code true} quando são encontrados termos característicos da área de amigos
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
     * Verifica se existem controlos de interface visíveis na área de amigos.
     *
     * @return {@code true} quando existe pelo menos um controlo visível
     */
    public boolean hasVisibleFriendsControls() {
        return isElementVisible(FRIENDS_CONTROLS);
    }
}
