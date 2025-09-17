package pages;

import dev.failsafe.internal.util.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pages.locators.ProductsLocators;
import utils.GeneralUtils;

import java.util.List;

import static utils.GeneralUtils.silentSleep;

public class CartPage extends BasePage{
    public CartPage(WebDriver driver) {
        super(driver);
    }

    ProductsPage page = new ProductsPage(driver); // cria instância

    private By tableRows = By.cssSelector("tbody tr");
    private By deleteButton = By.cssSelector(".cart_quantity_delete");

    public void addProductsToCart() {
        visitPage("/product_details/1");
        page.addProductPDP();
        visitPage("/product_details/2");
        page.addProductPDP();
        visitPage("/product_details/3");
        page.addProductPDP();
        visitPage("/product_details/4");
        page.addProductPDP();
        visitPage("/product_details/5");
        page.addProductPDP();
        visitPage("/product_details/6");
        page.addProductPDP();
        visitPage("/product_details/7");
        page.addProductPDP();

        visitPage("/view_cart");
//        silentSleep(3000);
    }

    public List<WebElement> getCartRows() {
        return driver.findElements(tableRows);
    }

    // Retorna quantidade de itens no carrinho
    public int getCartSize() {
        return getCartRows().size();
    }

    // Retorna o primeiro botão de deletar encontrado
    public WebElement getDeleteButton() {
        return driver.findElement(deleteButton);
    }

    // Clica no botão de deletar
    public void clickDeleteButton() {
        getDeleteButton().click();
    }
}
