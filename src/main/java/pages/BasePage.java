package pages;

import config.ConfigReader;
import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.Select;
import pages.data.SiteFunctionsData;
import pages.locators.SiteFunctionsLocators;


import java.time.Duration;
import java.util.List;
import java.util.Objects;

import static utils.GeneralUtils.silentSleep;

public abstract class BasePage {

    // Protected WebDriver reference for use in subclasses
    // Referência protegida do WebDriver para uso nas subclasses
    protected WebDriver driver;
    protected WebDriverWait wait;


    // Base URL retrieved from the config.properties file
    // URL base obtida do arquivo config.properties
    private final String baseUrl = ConfigReader.get("base.url");

    // Constructor that initializes the WebDriver instance
    // Construtor que inicializa a instância do WebDriver
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Navigates to a full URL formed by baseUrl + path
    // Navega para a URL completa formada por baseUrl + path
    public void visitPage(String path) {
        // Ensure baseUrl ends with "/" and path doesn't start with "/"
        // Garante que baseUrl termine com "/" e path não comece com "/"
        String finalUrl = baseUrl.endsWith("/") ? baseUrl : baseUrl + "/";
        finalUrl += path.startsWith("/") ? path.substring(1) : path;

        // Opens the constructed URL in the browser
        // Abre a URL construída no navegador
        driver.get(finalUrl);
    }

    public WebElement findElement(By locator) {
        return driver.findElement(locator);
    }

    public List<WebElement> findElements(By locator) {
        return driver.findElements(locator);
    }

    public void click(By locator) {
        waitForClickable(locator);
        findElement(locator).click();
    }

    public void type(By locator, String text) {
        if (Objects.equals(text, "@BACKSPACEKEY")) {
            findElement(locator).sendKeys(Keys.BACK_SPACE);
        } else if (Objects.equals(text, "@DELETEKEY")) {
            findElement(locator).sendKeys(Keys.DELETE);
        } else {
            findElement(locator).sendKeys(text);
        }
    }

    public void scrollToElement(By locator, long milliseconds) {
        WebElement element = findElement(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", element);
        silentSleep(milliseconds);
    }

    public void selectField(By locator, String option) {
        new Select(findElement(locator)).selectByVisibleText(option);
    }

    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void waitForUrlToBe(String expectedUrl) {
        wait.until(ExpectedConditions.urlToBe(expectedUrl));
    }

    public void validateUrl(String expectedUrl) {
        waitForUrlToBe(expectedUrl);
        if (!driver.getCurrentUrl().equals(expectedUrl)) {
            throw new AssertionError("Incorrect URL! Expected: " + expectedUrl + ", Current: " + driver.getCurrentUrl());
        }
    }

    public String getTextMessage(By locator) {
        WebElement messageElement = findElement(locator);
        return messageElement.getText().trim();
    }

    public void injectCookies(String sessionIdValue, String domain) {
        // 1. Cria o cookie de sessão
        Cookie sessionCookie = new Cookie.Builder("sessionid", sessionIdValue)
                .domain(domain) // exemplo: "sua-aplicacao.com"
                .path("/")
                .isHttpOnly(true)
                .isSecure(true) // se for HTTPS
                .build();

        // 2. Injeta o cookie
        driver.manage().addCookie(sessionCookie);

        // 3. Recarrega a página já autenticado
        driver.navigate().refresh();
    }



}
