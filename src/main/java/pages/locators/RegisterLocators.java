package pages.locators;

import org.openqa.selenium.By;
import pages.data.RegisterData;

public class RegisterLocators {

    public static class RegisterForm {

        public static class Messages {
            public static By emailExist = By.cssSelector(".signup-form p");
        }

        public static class Fields {

            public static By name = By.cssSelector("[data-qa='signup-name']");
            public static By email = By.cssSelector("[data-qa='signup-email']");

        }

        public static class Buttons {
            public static By signup = By.cssSelector("[data-qa='signup-button']");
        }


    }

    public static class AccountInformation {
        public static class Buttons {
            public static By titleGender() {
                String xpath = String.format(
                        "//div[contains(@class, 'radio-inline')]/label[contains(normalize-space(.), '%s')]",
                        RegisterData.genderTitle
                );
                return By.xpath(xpath);
            }
            public static By newsletter = By.id("newsletter");
            public static By offers = By.id("optin");
            public static By createAccount = By.cssSelector("[data-qa='create-account']");
            public static By continueButton = By.cssSelector("[data-qa='continue-button']");
            public static By deleteAccount = By.className("fa-trash-o");
            public static By signupLogin = By.className("fa-lock");
        }

        public static class  Fields {
            public static By password = By.id("password");
            public static By firstName = By.id("first_name");
            public static By lastName = By.id("last_name");
            public static By company = By.id("company");
            public static By addressOne = By.id("address1");
            public static By addressTwo = By.id("address2");
            public static By state = By.id("state");
            public static By city = By.id("city");
            public static By zipcode = By.id("zipcode");
            public static By mobileNumber = By.id("mobile_number");

        }

        public static class  Selectors {
            public static class DateOfBirth {
                public static By day = By.id("days");
                public static By month = By.id("months");
                public static By year = By.id("years");
            }
            public static By country = By.id("country");

        }
    }
}