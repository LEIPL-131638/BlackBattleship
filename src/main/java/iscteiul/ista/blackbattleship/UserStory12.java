package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest12} do ficheiro
 * {@code TestSuite_130501.side}: consultar o {@code changelog}, o artigo {@code ranka}
 * no blogue e o portal de documentação para programadores.
 */
public class UserStory12 {

    private static final String CHANGELOG_URL = "https://papergames.io/en/changelog";
    private static final String BLOG_RANKA_URL = "https://papergames.io/en/blog/ranka";
    private static final String DEVELOPERS_URL = "https://developers.papergames.io/";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageBodyCss = By.cssSelector("body");
    private final By pageBodyXpath = By.xpath("//body");

    private final By headingCss = By.cssSelector("h1, h2");
    private final By headingXpath = By.xpath("//h1 | //h2");

    /**
     * Inicializa o Page Object com a instância ativa do {@link WebDriver}
     * e configura a espera explícita.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory12(WebDriver driver) {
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
     * Abre a página de novidades ({@code /en/changelog}).
     */
    public void openChangelogPage() {
        driver.get(CHANGELOG_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Abre o artigo {@code ranka} no blogue ({@code /en/blog/ranka}).
     */
    public void openBlogRankaPage() {
        driver.get(BLOG_RANKA_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Abre o portal de documentação para programadores ({@code https://developers.papergames.io/}).
     */
    public void openDevelopersPortal() {
        driver.get(DEVELOPERS_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1500);
    }

    /**
     * Obtém o texto do cabeçalho principal visível na página atual.
     *
     * @return texto do cabeçalho
     */
    public String getMainHeadingText() {
        return findVisibleElement(headingCss, headingXpath).getText();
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
     * Obtém o texto visível do corpo da página atual.
     *
     * @return texto do elemento {@code body}
     */
    public String getBodyText() {
        return findVisibleElement(pageBodyCss, pageBodyXpath).getText();
    }
}
