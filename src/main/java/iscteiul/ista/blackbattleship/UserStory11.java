package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest11} do ficheiro
 * {@code TestSuite_130501.side}: navegar a partir da Batalha Naval para outros jogos
 * do catálogo da plataforma ({@code Chess}, {@code Checkers} e {@code Connect 4}).
 */
public class UserStory11 {

    private static final String BATTLESHIP_URL = "https://papergames.io/en/battleship";
    private static final String CHESS_URL = "https://papergames.io/en/chess";
    private static final String CHECKERS_URL = "https://papergames.io/en/checkers";
    private static final String CONNECT4_URL = "https://papergames.io/en/connect4";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageBodyCss = By.cssSelector("body");
    private final By pageBodyXpath = By.xpath("//body");

    private final By chessLinkCss = By.cssSelector("a[href*='/en/chess']");
    private final By chessLinkXpath = By.xpath("//a[contains(@href, '/en/chess')]");

    private final By checkersLinkCss = By.cssSelector("a[href*='/en/checkers']");
    private final By checkersLinkXpath = By.xpath("//a[contains(@href, '/en/checkers')]");

    private final By connect4LinkCss = By.cssSelector("a[href*='/en/connect4']");
    private final By connect4LinkXpath = By.xpath("//a[contains(@href, '/en/connect4')]");

    /**
     * Inicializa o Page Object com a instância ativa do {@link WebDriver}
     * e configura a espera explícita.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory11(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /**
     * Aguarda durante um número de milissegundos para aproximar a execução
     * do ritmo de utilização humano na interface gráfica.
     *
     * @param millis tempo de pausa em milissegundos
     */
    public void humanPause(long millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**
     * Localiza um elemento visível usando primeiro o seletor CSS e, se necessário, o XPath.
     *
     * @param cssLocator   localizador CSS principal
     * @param xpathLocator localizador XPath alternativo
     * @return {@link WebElement} visível na página
     */
    private WebElement findVisibleElement(By cssLocator, By xpathLocator) {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(cssLocator));
        } catch (Exception ignored) {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(xpathLocator));
        }
    }

    /**
     * Navega para um jogo clicando na respetiva ligação se estiver acessível,
     * ou abrindo o URL diretamente em caso de fallback.
     *
     * @param cssLocator   localizador CSS da ligação do jogo
     * @param xpathLocator localizador XPath alternativo da ligação
     * @param fallbackUrl  URL direto do jogo
     */
    private void navigateToGame(By cssLocator, By xpathLocator, String fallbackUrl) {
        try {
            WebElement link = new WebDriverWait(driver, Duration.ofSeconds(4))
                    .until(ExpectedConditions.elementToBeClickable(cssLocator));
            link.click();
        } catch (Exception firstError) {
            try {
                WebElement link = new WebDriverWait(driver, Duration.ofSeconds(3))
                        .until(ExpectedConditions.elementToBeClickable(xpathLocator));
                link.click();
            } catch (Exception ignored) {
                driver.get(fallbackUrl);
            }
        }
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Abre a página de Batalha Naval como ponto de partida da navegação no catálogo.
     */
    public void openBattleshipPage() {
        driver.get(BATTLESHIP_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Navega para a página do jogo de Xadrez ({@code /en/chess}).
     */
    public void openChessGame() {
        navigateToGame(chessLinkCss, chessLinkXpath, CHESS_URL);
    }

    /**
     * Navega para a página do jogo de Damas ({@code /en/checkers}).
     */
    public void openCheckersGame() {
        navigateToGame(checkersLinkCss, checkersLinkXpath, CHECKERS_URL);
    }

    /**
     * Navega para a página do jogo Connect 4 ({@code /en/connect4}).
     */
    public void openConnect4Game() {
        navigateToGame(connect4LinkCss, connect4LinkXpath, CONNECT4_URL);
    }

    /**
     * Obtém o URL atual carregado no browser.
     *
     * @return URL atual
     */
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    /**
     * Obtém o título da página atual.
     *
     * @return título da página
     */
    public String getPageTitle() {
        return driver.getTitle();
    }

    /**
     * Obtém o texto visível do corpo da página atual.
     *
     * @return texto do elemento {@code body}
     */
    public String getBodyText() {
        return findVisibleElement(pageBodyCss, pageBodyXpath).getText();
    }
}
