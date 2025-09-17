package helpers;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.RegisterPage;
import pages.data.RegisterData;


public class RegisterHelpers extends BasePage {
    private RegisterPage registerPage;

    public RegisterHelpers(WebDriver driver) {
        super(driver); // Reuses the WebDriver from BasePage
        // Reaproveita o WebDriver da classe pai (BasePage)
        this.registerPage = new RegisterPage(driver);
    }

    public void goToSignup(String email) {
        registerPage.fillName(RegisterData.fullName);
        registerPage.fillEmail(email);
        registerPage.clickSignup();
    }

    public void fillRegistrationForm() {
        registerPage.scrollToGenderButton();
        registerPage.clickGenderButton();

        registerPage.fillPassword(RegisterData.password);

        registerPage.selectBirthDay(RegisterData.Birthday.day);
        registerPage.selectBirthMonth(RegisterData.Birthday.month);
        registerPage.selectBirthYear(RegisterData.Birthday.year);

        registerPage.scrollToNewsletter();
        if (RegisterData.newsletter) {
            registerPage.clickNewsletter();
        }

        registerPage.scrollToOffers();
        if (RegisterData.specialOffers) {
            registerPage.clickOffers();
        }

        registerPage.fillFirstName(RegisterData.firstName);
        registerPage.fillLastName(RegisterData.lastName);
        registerPage.fillCompany(RegisterData.company);
        registerPage.fillAddressOne(RegisterData.firstAddress);
        registerPage.fillAddressTwo(RegisterData.secondAddress);
        registerPage.selectCountry(RegisterData.country);
        registerPage.fillState(RegisterData.state);
        registerPage.fillCity(RegisterData.city);
        registerPage.fillZipcode(RegisterData.zipCode);
        registerPage.fillMobileNumber(RegisterData.mobileNumber);
    }


}
