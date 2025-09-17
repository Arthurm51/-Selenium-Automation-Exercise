package pages.locators;

import org.openqa.selenium.By;

public class LoginLocators {

    public static class LoginForm {
        public static class Fields {
            public static By email = By.cssSelector("[data-qa='login-email']");
            public static By password = By.cssSelector("[data-qa='login-password']");
        }

        public static class Buttons {
            public static By login = By.cssSelector("[data-qa='login-button']");
            public static By logout = By.xpath("//a[@href='/logout']");
        }

        public static class Elements {
            public static By header = By.id("header");
        }

        public static class Messages {
            public static By loginError = By.cssSelector(".login-form p");
        }
    }
}
