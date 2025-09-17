package helpers;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.SiteFunctionsPage;
import pages.data.LoginData;
import pages.locators.LoginLocators;
import utils.GeneralUtils;

public class SiteFunctionsHelpers extends BasePage {

    private SiteFunctionsPage functionsPage;

    public SiteFunctionsHelpers(WebDriver driver) {
        super(driver);
        this.functionsPage = new SiteFunctionsPage(driver);
    }

    public void goToContactForm(){
        functionsPage.clickContactUs();
    }

    public void fillContactForm(String name, String email, String subject, String message, String uploadFile){
        functionsPage.fillName(name);
        functionsPage.fillEmail(email);
        functionsPage.fillSubject(subject);
        functionsPage.fillMessage(message);
        functionsPage.uploadFile(uploadFile);
    }

    public void submitContactForm(){

        functionsPage.clickSubmitForm();
    }

    public void  validateAlert(String message){
        GeneralUtils utils = new GeneralUtils(driver);
        Alert alert = utils.getAlertBox();
        String alertText = alert.getText();

        Assert.assertEquals("Texto do alert incorreto!", message, alertText);

        alert.accept(); // equivalente a clicar em OK

    }



}
