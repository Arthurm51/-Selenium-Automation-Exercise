package pages.locators;

import org.openqa.selenium.By;

public class ProductsLocators {
    public static class Buttons {
        public static By modalViewCart = By.cssSelector(".text-center [href='/view_cart']");
        public static By products = By.cssSelector("[href='/products']");
        public static By firstProduct = By.cssSelector(".features_items .choose");
        public static By addToCartPDP = By.cssSelector(".product-information .cart");
        public static By goToTopPage = By.id("scrollUp");
        public static By addToCartPLP = By.className("add-to-cart");
        public static By deleteProduct = By.className("cart_quantity_delete");
    }
    public static class Locators {
        public static By productsList = By.className("features_items");
        public static By productInformationBox = By.className("product-information");
//        public static By addedToCartMessage = By.className("text-center");
        public static By addedToCartMessage = By.cssSelector(".modal-body .text-center");

    }
    public static class Fields {
        public static By quantity = By.id("quantity");

    }
}
