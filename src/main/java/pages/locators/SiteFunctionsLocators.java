package pages.locators;

import org.openqa.selenium.By;

public class SiteFunctionsLocators {
    public static class Fields {
        public static By email = By.cssSelector("[data-qa='email']");
        public static By name = By.cssSelector("[data-qa='name']");
        public static By subject = By.cssSelector("[data-qa='subject']");
        public static By message = By.cssSelector("[data-qa='message']");
        public static By uploadFile = By.name("upload_file");
    }
    public static class Buttons {
        public static By contactUs = By.xpath("//a[@href='/contact_us']");
        public static By submitButton = By.cssSelector("[data-qa='submit-button']");
    }
    public static class Messages {
        public static By success = By.cssSelector(".status.alert.alert-success");
    }


}
