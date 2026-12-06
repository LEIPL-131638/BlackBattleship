package iscteiul.ista.blackbattleship;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/**
 * Base Page Object com operações comuns às páginas da plataforma PaperGames.
 * As classes correspondentes a cada User Story especializam esta classe.
 */
public abstract class AbstractPaperGamesPage {

    private static final Duration EXPLICIT_WAIT = Duration.ofSeconds(20);
    private static final By PAGE_BODY = By.tagName("body");
    private static final By PAGE_HEADINGS = By.cssSelector("h1, h2, [role='heading']");

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    /**
     * Inicializa o Page Object com o browser e configura a espera explícita.
     *
     * @param driver instância ativa de WebDriver
     */
    protected AbstractPaperGamesPage(WebDriver driver) {
        this.driver = Objects.requireNonNull(driver, "O WebDriver não pode ser nulo");
        this.wait = new WebDriverWait(driver, EXPLICIT_WAIT);
    }

    /**
     * Abre um endereço e aguarda o carregamento do DOM e a visibilidade do corpo da página.
     *
     * @param url endereço completo a abrir
     */
    protected void openUrl(String url) {
        driver.get(url);
        wait.until(webDriver -> "complete".equals(
                ((JavascriptExecutor) webDriver).executeScript("return document.readyState")
        ));
        wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_BODY));
    }

    /**
     * Obtém o URL atual do browser.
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
     * Obtém o texto visível do corpo da página.
     *
     * @return texto do corpo da página
     */
    public String getBodyText() {
        WebElement body = wait.until(ExpectedConditions.visibilityOfElementLocated(PAGE_BODY));
        return body.getText().trim();
    }

    /**
     * Obtém o texto do primeiro cabeçalho visível da página.
     *
     * @return texto do cabeçalho ou uma cadeia vazia quando não existe
     */
    public String getMainHeadingText() {
        List<WebElement> headings = driver.findElements(PAGE_HEADINGS);
        for (WebElement heading : headings) {
            if (heading.isDisplayed() && !heading.getText().isBlank()) {
                return heading.getText().trim();
            }
        }
        return "";
    }

    /**
     * Verifica se existe pelo menos um elemento visível para o localizador indicado.
     *
     * @param locator localizador CSS ou XPath
     * @return {@code true} quando existe um elemento visível
     */
    protected boolean isElementVisible(By locator) {
        for (WebElement element : driver.findElements(locator)) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Verifica se o texto da página contém pelo menos uma das expressões indicadas.
     *
     * @param phrases expressões a procurar, sem distinção entre maiúsculas e minúsculas
     * @return {@code true} quando uma das expressões está presente
     */
    protected boolean bodyContainsAny(String... phrases) {
        String bodyText = getBodyText().toLowerCase(Locale.ROOT);
        for (String phrase : phrases) {
            if (bodyText.contains(phrase.toLowerCase(Locale.ROOT))) {
                return true;
            }
        }
        return false;
    }

    /**
     * Deteta uma mensagem explícita de que a funcionalidade exige autenticação.
     * Não considera suficiente a mera presença de uma ligação genérica "Sign in" no menu.
     *
     * @return {@code true} quando a página apresenta uma mensagem de autenticação necessária
     */
    public boolean isAuthenticationRequiredMessageDisplayed() {

        String normalizedBodyText = getBodyText()
                .toLowerCase(Locale.ROOT)
                .replaceAll("[^a-z0-9]+", " ")
                .trim();

        return normalizedBodyText.contains("you are not authenticated")
                || normalizedBodyText.contains("please sign in")
                || normalizedBodyText.contains("please log in")
                || normalizedBodyText.contains("you need to sign in")
                || normalizedBodyText.contains("you need to log in")
                || normalizedBodyText.contains("sign in to access")
                || normalizedBodyText.contains("sign in to view")
                || normalizedBodyText.contains("sign in to use")
                || normalizedBodyText.contains("log in to access")
                || normalizedBodyText.contains("log in to view")
                || normalizedBodyText.contains("you must be logged in")
                || normalizedBodyText.contains("login required")
                || normalizedBodyText.contains("create an account to");
    }
}
