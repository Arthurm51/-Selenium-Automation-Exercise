package tests.Login;

import helpers.GeneralHelpers;
import helpers.LoginHelpers;
import org.junit.Test;
import pages.data.LoginData;
import pages.locators.LoginLocators;
import tests.BaseTest;

public class LoginTest extends BaseTest {
    private GeneralHelpers generalHelpers;

//    Test Case 2: Login User with correct email and password
    @Test
    public void loginSuccess(){
        LoginHelpers login = new LoginHelpers(driver);
        login.visitPage("/login");

        login.doLogin(LoginData.existingEmail, LoginData.password);

        login.loggedOrNot(Boolean.TRUE);

    }

//    Test Case 3: Login User with incorrect email and password
    @Test
    public void loginWithIncorrectEmail(){
        LoginHelpers login = new LoginHelpers(driver);
        login.visitPage("/login");

        login.doLogin("emailincorreto51@gmail.com", LoginData.password);

        login.loggedOrNot(Boolean.FALSE);

        generalHelpers = new GeneralHelpers(driver);
        generalHelpers.validateMessage(LoginLocators.LoginForm.Messages.loginError, LoginData.emailOrPassIncorrect);


    }

//    Test Case 3: Login User with incorrect email and password
    @Test
    public void loginWithIncorrectPassword(){
        LoginHelpers login = new LoginHelpers(driver);
        login.visitPage("/login");

        login.doLogin(LoginData.existingEmail, "incorrect");

        login.loggedOrNot(Boolean.FALSE);

        generalHelpers = new GeneralHelpers(driver);
        generalHelpers.validateMessage(LoginLocators.LoginForm.Messages.loginError, LoginData.emailOrPassIncorrect);


    }

//    Test Case 4: Logout User
    @Test
    public void logoutUser() {
        LoginHelpers login = new LoginHelpers(driver);

        // injeta o sessionid já válido
//        login.injectSessionCookie("osgbr1avi1uygb5d162iwr2juluwetxl", "www.automationexercise.com");
        login.visitPage("/login");

        login.doLogin(LoginData.existingEmail, LoginData.password);

        // valida que está logado
        login.loggedOrNot(true);

        login.doLogout();

        login.loggedOrNot(false);



    }

}
