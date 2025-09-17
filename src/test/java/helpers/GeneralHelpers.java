package helpers;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.BasePage;

import java.util.List;

public class GeneralHelpers extends BasePage {

    public GeneralHelpers(WebDriver driver) {
        super(driver); // Reuses the WebDriver from BasePage
        // Reaproveita o WebDriver da classe pai (BasePage)
    }


    public void validateMessage(By locator, String expectedMessage){
        String actualMessage = getTextMessage(locator);
        Assert.assertEquals("Mensagem de validação incorreta", expectedMessage, actualMessage);
    }

    public void elementExists(By locator, boolean exists){
        List<WebElement> elements = findElements(locator);
        if (exists){
            Assert.assertTrue("Elemento nao existe", !elements.isEmpty());
        }else{
            Assert.assertTrue("Elemento existe", elements.isEmpty());
        }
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
