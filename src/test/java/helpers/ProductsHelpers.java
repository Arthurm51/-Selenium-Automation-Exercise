package helpers;

import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.ProductsPage;
import pages.data.ProductsData;
import pages.locators.CartLocators;
import pages.locators.ProductsLocators;

public class ProductsHelpers extends BasePage {
    private ProductsPage productsPage;
    private GeneralHelpers generalHelpers;


    public ProductsHelpers(WebDriver driver) {
        super(driver);
        this.productsPage = new ProductsPage(driver);
    }

    public void validateCartQuantity(String productQuantity){
        generalHelpers = new GeneralHelpers(driver);
        generalHelpers.validateMessage(CartLocators.Buttons.cartQuantity, productQuantity);

    }

    public void validateInPDP(){
        generalHelpers = new GeneralHelpers(driver);
        generalHelpers.elementExists(ProductsLocators.Fields.quantity, Boolean.TRUE);
        generalHelpers.elementExists(ProductsLocators.Buttons.addToCartPDP, Boolean.TRUE);
        generalHelpers.elementExists(ProductsLocators.Locators.productsList, Boolean.FALSE);
    }

    public void validateAddedCartMessageModal(){
        generalHelpers = new GeneralHelpers(driver);
        generalHelpers.validateMessage(ProductsLocators.Locators.addedToCartMessage, ProductsData.productAddedMessage);

    }

    public void bottomAndTopPage(){
        productsPage.scrollToProductList();
        productsPage.goToTopPage();
    }

    public void goToFirstProduct(){
        productsPage.scrollToFirstProduct();
        productsPage.clickFirstProduct();
        productsPage.checkProductBox();
    }

    public void changeQuantityAndAddProduct(String productQuantity){
        productsPage.changeQuantity(productQuantity);
        productsPage.addProductPDP();

    }
    public void validateModalProductAdded(){
        productsPage.waitModalVisibility();
        validateAddedCartMessageModal();
    }

    public void goToCartViaModal(){
        productsPage.modalGoToCart();
    }

    public void addToCartViaPLP(){
        productsPage.scrollToFirstProduct();
        productsPage.addProductPLP();

    }
}
