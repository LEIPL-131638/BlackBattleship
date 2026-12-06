package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/**
 * Page Object Class correspondente ao cenário {@code UserStoryTest9} do ficheiro
 * {@code TestSuite_130501.side}: explorar a loja do PaperGames e as categorias
 * de moedas virtuais, emojis e avatares.
 */
public class UserStory9 {

    private static final String SHOP_URL = "https://papergames.io/en/shop";
    private static final String VIRTUAL_COINS_URL = "https://papergames.io/en/shop/virtual-coins";
    private static final String EMOJIS_URL = "https://papergames.io/en/shop/emojis";
    private static final String AVATARS_URL = "https://papergames.io/en/shop/avatars";

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By pageBodyCss = By.cssSelector("body");
    private final By pageBodyXpath = By.xpath("//body");

    private final By virtualCoinsLinkCss = By.cssSelector("a[href*='/en/shop/virtual-coins']");
    private final By virtualCoinsLinkXpath = By.xpath("//a[contains(@href, '/en/shop/virtual-coins')]");

    private final By emojisLinkCss = By.cssSelector("a[href*='/en/shop/emojis']");
    private final By emojisLinkXpath = By.xpath("//a[contains(@href, '/en/shop/emojis')]");

    private final By avatarsLinkCss = By.cssSelector("a[href*='/en/shop/avatars']");
    private final By avatarsLinkXpath = By.xpath("//a[contains(@href, '/en/shop/avatars')]");

    /**
     * Inicializa o Page Object com a instância ativa do {@link WebDriver}
     * e configura a espera explícita.
     *
     * @param driver instância ativa do Selenium WebDriver
     */
    public UserStory9(WebDriver driver) {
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
     * Clica numa ligação da loja se estiver disponível; caso contrário, navega diretamente para o URL.
     *
     * @param cssLocator   localizador CSS da ligação
     * @param xpathLocator localizador XPath alternativo da ligação
     * @param fallbackUrl  URL direto da secção
     */
    private void navigateToSection(By cssLocator, By xpathLocator, String fallbackUrl) {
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
     * Abre a página principal da loja ({@code https://papergames.io/en/shop}).
     */
    public void openShopPage() {
        driver.get(SHOP_URL);
        findVisibleElement(pageBodyCss, pageBodyXpath);
        humanPause(1200);
    }

    /**
     * Navega para a secção de moedas virtuais ({@code /en/shop/virtual-coins}).
     */
    public void openVirtualCoinsSection() {
        navigateToSection(virtualCoinsLinkCss, virtualCoinsLinkXpath, VIRTUAL_COINS_URL);
    }

    /**
     * Navega para a secção de emojis ({@code /en/shop/emojis}).
     */
    public void openEmojisSection() {
        navigateToSection(emojisLinkCss, emojisLinkXpath, EMOJIS_URL);
    }

    /**
     * Navega para a secção de avatares ({@code /en/shop/avatars}).
     */
    public void openAvatarsSection() {
        navigateToSection(avatarsLinkCss, avatarsLinkXpath, AVATARS_URL);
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
