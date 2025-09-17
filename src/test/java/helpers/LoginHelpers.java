package helpers;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.LoginPage;
import pages.data.LoginData;
import pages.locators.LoginLocators;


public class LoginHelpers extends BasePage {

    private LoginPage loginPage;

    public LoginHelpers(WebDriver driver) {
        super(driver); // Reuses the WebDriver from BasePage
        // Reaproveita o WebDriver da classe pai (BasePage)
        this.loginPage = new LoginPage(driver);
    }

    public void doLogin(String email, String password){
        loginPage.fillEmail(email);
        loginPage.fillPassword(password);
        loginPage.clickLogin();
    }

    public void doLogout(){
        loginPage.clickLogout();
    }

    public void  loggedOrNot(Boolean logged){
        String loggedMessage = loginPage.getTextMessage(LoginLocators.LoginForm.Elements.header);
        if(logged){
            Assert.assertTrue("Mensagem de usuário logado não encontrada",
                    loggedMessage.contains(String.format("%s %s", LoginData.loggedMessage, LoginData.firstName)));
        } else {
            Assert.assertFalse("Mensagem de usuário logado encontrada",
                    loggedMessage.contains((LoginData.loggedMessage)));
        }

    }



//    public void injectSessionCookie(String sessionIdValue, String domain) {
//
//        loginPage.injectCookies(sessionIdValue, domain);
//
//    }


}
