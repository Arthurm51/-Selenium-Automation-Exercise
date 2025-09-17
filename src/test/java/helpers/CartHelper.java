package helpers;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import pages.BasePage;
import pages.CartPage;
import pages.ProductsPage;
import pages.locators.CartLocators;

public class CartHelper extends BasePage {
    private CartPage cartPage;
    private GeneralHelpers generalHelpers;


    public CartHelper(WebDriver driver) {
        super(driver);
        this.cartPage = new CartPage(driver);
    }

    public void addProductsToCart(){
        cartPage.addProductsToCart();

    }

    public void deleteProducts(String quantity) {
        int totalItemsAntes = cartPage.getCartSize();
        System.out.println("Produtos no carrinho antes da exclusão: " + totalItemsAntes);

        Assert.assertTrue("Não há itens no carrinho para excluir!", totalItemsAntes > 0);

        int esperado;

        if (quantity.equalsIgnoreCase("all")) {
            esperado = 0;
            for (int i = 0; i < totalItemsAntes; i++) {
                cartPage.clickDeleteButton();
                aguardaAtualizacao();
            }
        } else {
            int qtd = Integer.parseInt(quantity);

            if (qtd > totalItemsAntes) {
                throw new IllegalArgumentException("Você pediu para excluir " + qtd + " itens, mas só existem " + totalItemsAntes);
            }

            esperado = totalItemsAntes - qtd;

            for (int i = 0; i < qtd; i++) {
                cartPage.clickDeleteButton();
                aguardaAtualizacao();
            }
        }

        int totalItemsDepois = cartPage.getCartSize();
        System.out.println("Produtos no carrinho depois da exclusão: " + totalItemsDepois);

        Assert.assertEquals(
                "O número de produtos no carrinho não está correto após a exclusão!",
                esperado,
                totalItemsDepois
        );
    }

    private void aguardaAtualizacao() {
        try {
            Thread.sleep(1000); // Melhor trocar depois por WebDriverWait
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
