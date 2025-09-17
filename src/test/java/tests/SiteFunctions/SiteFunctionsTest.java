package tests.SiteFunctions;

import helpers.GeneralHelpers;
import helpers.SiteFunctionsHelpers;
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.Alert;
import pages.data.SiteFunctionsData;
import pages.locators.SiteFunctionsLocators;
import tests.BaseTest;
import utils.GeneralUtils;
import java.io.File;

public class SiteFunctionsTest extends BaseTest {
    private GeneralHelpers generalHelpers;


//    Test Case 6: Contact Us Form
    @Test
    public void contactForm() {
    SiteFunctionsHelpers siteFunctions = new SiteFunctionsHelpers(driver);

    String relativePath = SiteFunctionsData.uploadFileRelativePath;

    String absolutePath = new File(relativePath).getAbsolutePath();

    siteFunctions.visitPage("/");

    siteFunctions.goToContactForm();

    siteFunctions.fillContactForm(SiteFunctionsData.name, SiteFunctionsData.email, SiteFunctionsData.subject, SiteFunctionsData.message, absolutePath);

    siteFunctions.submitContactForm();

    siteFunctions.validateAlert(SiteFunctionsData.alertMessage);

    generalHelpers = new GeneralHelpers(driver);
    generalHelpers.validateMessage(SiteFunctionsLocators.Messages.success, SiteFunctionsData.successMessageContactForm);


    }
}
