package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest10} do ficheiro
 * {@code TestSuite_130501.side}: consultar as páginas de planos e subscrições
 * ({@code Gruppo}, {@code Plus} e {@code Games as a Service}).
 */
public class UserStory10 {

    private static final String GRUPPO_URL = "https://papergames.io/en/pricing/gruppo";
    private static final String PLUS_URL = "https://papergames.io/en/pricing/plus";
    private static final String GAAS_URL = "https://papergames.io/en/pricing/games-as-a-service";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageBodyCss = By.cssSelector("body");
    private final By pageBodyXpath = By.xpath("//body");

    private final By mainHeadingCss = By.cssSelector("h1, h2");
    private final By mainHeadingXpath = By.xpath("//h1 | //h2");

    /**
     * Inicializa o Page Object com a instância ativa do {@link WebDriver}
     * e configura a espera explícita.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory10(WebDriver driver) {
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
     * Abre a página do plano {@code Gruppo} ({@code /en/pricing/gruppo}).
     */
    public void openGruppoPricingPage() {
        driver.get(GRUPPO_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Abre a página do plano {@code Plus} ({@code /en/pricing/plus}).
     */
    public void openPlusPricingPage() {
        driver.get(PLUS_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Abre a página da modalidade {@code Games as a Service} ({@code /en/pricing/games-as-a-service}).
     */
    public void openGamesAsAServicePricingPage() {
        driver.get(GAAS_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Obtém o texto do cabeçalho principal visível na página atual.
     *
     * @return texto do cabeçalho principal
     */
    public String getMainHeadingText() {
        return findVisibleElement(mainHeadingCss, mainHeadingXpath).getText();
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
