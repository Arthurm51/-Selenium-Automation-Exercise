package pages;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import pages.locators.LoginLocators;

public class LoginPage extends BasePage{
    public LoginPage(WebDriver driver) {
        super(driver); // Reuses the WebDriver from BasePage
        // Reaproveita o WebDriver da BasePage
    }

    public void fillEmail(String email) {
        type(LoginLocators.LoginForm.Fields.email, email);
    }
    public void fillPassword(String password) {
        type(LoginLocators.LoginForm.Fields.password, password);
    }
    public void clickLogin() {
        click(LoginLocators.LoginForm.Buttons.login);
    }
    public void clickLogout() {
        click(LoginLocators.LoginForm.Buttons.logout);
    }
//    public void injectCookies(String sessionIdValue, String domain) {
//        // 1. Cria o cookie de sessão
//        Cookie sessionCookie = new Cookie.Builder("sessionid", sessionIdValue)
//                .domain(domain) // exemplo: "sua-aplicacao.com"
//                .path("/")
//                .isHttpOnly(true)
//                .isSecure(true) // se for HTTPS
//                .build();
//
//        // 2. Injeta o cookie
//        driver.manage().addCookie(sessionCookie);
//
//        // 3. Recarrega a página já autenticado
//        driver.navigate().refresh();
//    }


}
