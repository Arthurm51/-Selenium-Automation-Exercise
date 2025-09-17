package tests.Resgister;

import helpers.GeneralHelpers;
import helpers.LoginHelpers;
import helpers.RegisterHelpers;
import org.junit.Test;
import pages.data.LoginData;
import pages.data.RegisterData;
import pages.locators.LoginLocators;
import pages.locators.RegisterLocators;
import tests.BaseTest;
import utils.GeneralUtils;


public class RegisterTest extends BaseTest {

    private GeneralHelpers generalHelpers;
    private LoginHelpers loginHelpers;


//    Test Case 1: Register User
    @Test
    public void registerAndDeleteAccount(){

        RegisterHelpers register = new RegisterHelpers(driver);
        loginHelpers = new LoginHelpers(driver);
        generalHelpers = new GeneralHelpers(driver);
        register.visitPage("/login");

        register.goToSignup(RegisterData.email);

        register.validateUrl("https://www.automationexercise.com/signup");

        register.fillRegistrationForm();

        register.scrollToElement(RegisterLocators.AccountInformation.Buttons.createAccount, 500);
        register.click(RegisterLocators.AccountInformation.Buttons.createAccount);

        register.click(RegisterLocators.AccountInformation.Buttons.continueButton);
        register.click(RegisterLocators.AccountInformation.Buttons.deleteAccount);
        register.click(RegisterLocators.AccountInformation.Buttons.continueButton);

        register.findElement(RegisterLocators.AccountInformation.Buttons.signupLogin);

        register.visitPage("/login");

        loginHelpers.doLogin(RegisterData.email, "Password");

        generalHelpers.validateMessage(LoginLocators.LoginForm.Messages.loginError, LoginData.emailOrPassIncorrect);


    }

//    Test Case 5: Register User with existing email
    @Test
    public void RegisterUserWithExistingEmail(){
        RegisterHelpers register = new RegisterHelpers(driver);
        register.visitPage("/login");

        register.goToSignup(LoginData.existingEmail);

        generalHelpers = new GeneralHelpers(driver);
        generalHelpers.validateMessage(RegisterLocators.RegisterForm.Messages.emailExist, RegisterData.emailAlreadyExtistMessage);
        GeneralUtils.silentSleep(1000);

    }
}
