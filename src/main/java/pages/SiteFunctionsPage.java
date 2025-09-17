package pages;

import org.openqa.selenium.WebDriver;
import pages.locators.SiteFunctionsLocators;

public class SiteFunctionsPage extends BasePage {

    public SiteFunctionsPage(WebDriver driver) {
        super(driver);
    }

    public void clickContactUs() {
        click(SiteFunctionsLocators.Buttons.contactUs);
    }
    public void fillName(String name) {
        type(SiteFunctionsLocators.Fields.name, name);
    }
    public void fillEmail(String email) {
        type(SiteFunctionsLocators.Fields.email, email);
    }
    public void fillSubject(String subject) {
        type(SiteFunctionsLocators.Fields.subject, subject);
    }
    public void fillMessage(String message) {
        type(SiteFunctionsLocators.Fields.message, message);
    }
    public void uploadFile(String uploadFile) {
        type(SiteFunctionsLocators.Fields.uploadFile, uploadFile);
    }
    public void clickSubmitForm() {
        scrollToElement(SiteFunctionsLocators.Buttons.submitButton, 500);
        click(SiteFunctionsLocators.Buttons.submitButton);
    }
}


