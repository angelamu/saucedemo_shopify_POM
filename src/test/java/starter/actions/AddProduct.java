package starter.actions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.steps.UIInteractionSteps;
import starter.pageobjects.CatalogPage;
import starter.pageobjects.SaucedemoPage;
import starter.pageobjects.ShoppingCart;

import java.util.List;


public class AddProduct extends UIInteractionSteps {
    SaucedemoPage saucedemoPage;

    CatalogPage catalogPage;
    @Step("he add products to the shopping car'")
    public void addProductToCar() {
        saucedemoPage.clickFirstProduct();
        catalogPage.clickBtnAddToCar();
        catalogPage.esperarCarrito("(1)");
        saucedemoPage.clickHome();
        saucedemoPage.clickSecondProduct();
        catalogPage.clickBtnAddToCar();
        catalogPage.esperarCarrito("(2)");
        saucedemoPage.clickHome();
        saucedemoPage.clickMyCart();
    }
/*
    @Step("he should see the products in the car")
    public List<String> getProductsResults() {
        return findAll(ShoppingCart.FIRST_PRODUCT_SHOPPING_CART).texts();
    }*/
}
