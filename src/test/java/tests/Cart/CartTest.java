package tests.Cart;

import helpers.CartHelper;
import helpers.GeneralHelpers;
import helpers.LoginHelpers;
import org.junit.Test;
import tests.BaseTest;

import static utils.GeneralUtils.silentSleep;

public class CartTest extends BaseTest {
    private GeneralHelpers generalHelpers;


    //    Test Case 17: Remove Products From Cart
    @Test
    public void removeProductFromCart(){
        CartHelper cart = new CartHelper(driver);
        cart.addProductsToCart();
        cart.deleteProducts("all");
        silentSleep(2000);
    }
}
