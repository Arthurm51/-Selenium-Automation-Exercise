package pages;

import org.openqa.selenium.WebDriver;
import pages.locators.RegisterLocators;


public class RegisterPage extends BasePage {
    public RegisterPage(WebDriver driver) {
        super(driver); // Reuses the WebDriver from BasePage
        // Reaproveita o WebDriver da BasePage
    }

    public void fillName(String name) {
        type(RegisterLocators.RegisterForm.Fields.name, name);
    }

    public void fillEmail(String email) {
        type(RegisterLocators.RegisterForm.Fields.email, email);
    }

    public void clickSignup() {
        click(RegisterLocators.RegisterForm.Buttons.signup);
    }

    public void scrollToGenderButton() {
        scrollToElement(RegisterLocators.AccountInformation.Buttons.titleGender(), 500);
    }

    public void clickGenderButton() {
        click(RegisterLocators.AccountInformation.Buttons.titleGender());
    }

    public void fillPassword(String password) {
        type(RegisterLocators.AccountInformation.Fields.password, password);
    }

    public void selectBirthDay(String day) {
        selectField(RegisterLocators.AccountInformation.Selectors.DateOfBirth.day, day);
    }

    public void selectBirthMonth(String month) {
        selectField(RegisterLocators.AccountInformation.Selectors.DateOfBirth.month, month);
    }

    public void selectBirthYear(String year) {
        selectField(RegisterLocators.AccountInformation.Selectors.DateOfBirth.year, year);
    }

    public void scrollToNewsletter() {
        scrollToElement(RegisterLocators.AccountInformation.Buttons.newsletter, 500);
    }

    public void clickNewsletter() {
        click(RegisterLocators.AccountInformation.Buttons.newsletter);
    }

    public void scrollToOffers() {
        scrollToElement(RegisterLocators.AccountInformation.Buttons.offers, 500);
    }

    public void clickOffers() {
        click(RegisterLocators.AccountInformation.Buttons.offers);
    }

    public void fillFirstName(String firstName) {
        type(RegisterLocators.AccountInformation.Fields.firstName, firstName);
    }

    public void fillLastName(String lastName) {
        type(RegisterLocators.AccountInformation.Fields.lastName, lastName);
    }

    public void fillCompany(String company) {
        type(RegisterLocators.AccountInformation.Fields.company, company);
    }

    public void fillAddressOne(String address) {
        type(RegisterLocators.AccountInformation.Fields.addressOne, address);
    }

    public void fillAddressTwo(String address) {
        type(RegisterLocators.AccountInformation.Fields.addressTwo, address);
    }

    public void selectCountry(String country) {
        selectField(RegisterLocators.AccountInformation.Selectors.country, country);
    }

    public void fillState(String state) {
        type(RegisterLocators.AccountInformation.Fields.state, state);
    }

    public void fillCity(String city) {
        type(RegisterLocators.AccountInformation.Fields.city, city);
    }

    public void fillZipcode(String zipCode) {
        type(RegisterLocators.AccountInformation.Fields.zipcode, zipCode);
    }

    public void fillMobileNumber(String mobile) {
        type(RegisterLocators.AccountInformation.Fields.mobileNumber, mobile);
    }

}
