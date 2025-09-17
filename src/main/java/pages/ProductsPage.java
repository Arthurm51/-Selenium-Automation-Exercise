package pages;

import org.openqa.selenium.WebDriver;
import pages.data.ProductsData;
import pages.locators.CartLocators;
import pages.locators.LoginLocators;
import pages.locators.ProductsLocators;
import utils.GeneralUtils;

public class ProductsPage extends BasePage{
    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public void goToTopPage() {
        click(ProductsLocators.Buttons.goToTopPage);
        GeneralUtils.silentSleep(500);
    }
    public void scrollToProductList() {
        scrollToElement(ProductsLocators.Locators.productsList, 700);
    }
    public void scrollToFirstProduct() {
        scrollToElement(ProductsLocators.Buttons.firstProduct, 300);
    }
    public void clickFirstProduct() {
        click(ProductsLocators.Buttons.firstProduct);
    }
    public void checkProductBox() {
        findElement(ProductsLocators.Locators.productInformationBox);
    }
    public void changeQuantity(String productQuantity) {
        type(ProductsLocators.Fields.quantity, "@DELETEKEY");
        type(ProductsLocators.Fields.quantity, productQuantity);
    }
    public void addProductPDP() {
        click(ProductsLocators.Buttons.addToCartPDP);
    }
    public void waitModalVisibility(){
        waitForVisibility(ProductsLocators.Locators.addedToCartMessage);
    }
    public void modalGoToCart(){
        click(ProductsLocators.Buttons.modalViewCart);
    }
    public void addProductPLP(){
        click(ProductsLocators.Buttons.addToCartPLP);
    }








}
