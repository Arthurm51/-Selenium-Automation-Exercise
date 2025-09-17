package tests.Products;

import helpers.GeneralHelpers;
import helpers.ProductsHelpers;
import org.junit.Test;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.data.ProductsData;
import pages.locators.CartLocators;
import pages.locators.ProductsLocators;
import tests.BaseTest;
import utils.GeneralUtils;

public class ProductsTest extends BaseTest {
    private GeneralHelpers generalHelpers;


//    Test Case 8: Verify All Products and product detail page
    @Test
    public void goToPDP() {
        ProductsHelpers products = new ProductsHelpers(driver);

        products.visitPage("/");

        products.click(ProductsLocators.Buttons.products);
        products.bottomAndTopPage();
        products.goToFirstProduct();

        products.validateInPDP();

    }

//    Test Case 12: Add Products in Cart via pdp
    @Test
    public void addProductToCartPDP() {
        ProductsHelpers products = new ProductsHelpers(driver);
        String productQuantity = "2";
        products.visitPage("/product_details/1");
        products.changeQuantityAndAddProduct(productQuantity);
        products.validateModalProductAdded();
        products.goToCartViaModal();
        products.validateCartQuantity(productQuantity);


    }

//    Test Case 12: Add Products in Cart VIA PLP
    @Test
    public void addProductToCartPLP() {
        ProductsHelpers products = new ProductsHelpers(driver);
        products.visitPage("/products");


        products.addToCartViaPLP();

        products.validateModalProductAdded();
        products.validateAddedCartMessageModal();
        products.goToCartViaModal();
        products.validateCartQuantity("1");

    }


}
