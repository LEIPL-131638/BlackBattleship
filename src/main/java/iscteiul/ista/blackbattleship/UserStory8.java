package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Page Object Class para a US08: aceder à funcionalidade de chat da plataforma.
 */
public class UserStory8 extends AbstractPaperGamesPage {

    private static final String CHAT_URL = "https://papergames.io/en/chat";
    private static final By MESSAGE_COMPOSER = By.cssSelector(
            "textarea[placeholder*='message' i], input[placeholder*='message' i], "
                    + "input[aria-label*='message' i], [contenteditable='true'][data-placeholder*='message' i]"
    );

    /**
     * Inicializa o Page Object da funcionalidade de chat.
     *
     * @param driver instância ativa de WebDriver
     */
    public UserStory8(WebDriver driver) {
        super(driver);
    }

    /**
     * Abre a página de chat.
     */
    public void openChatPage() {
        openUrl(CHAT_URL);
    }

    /**
     * Verifica se a página apresenta informação relativa a chat ou mensagens.
     *
     * @return {@code true} quando são encontrados termos característicos do chat
     */
    public boolean hasChatInformation() {
        return bodyContainsAny("chat", "message", "messages", "inbox", "conversation");
    }

    /**
     * Verifica se existe um campo visível para escrever uma mensagem.
     *
     * @return {@code true} quando existe um campo de composição de mensagem visível
     */
    public boolean hasVisibleMessageComposer() {
        return isElementVisible(MESSAGE_COMPOSER);
    }
}
