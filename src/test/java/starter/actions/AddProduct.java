package starter.actions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.steps.UIInteractionSteps;
import starter.pageobjects.CatalogPage;
import starter.pageobjects.SaucedemoPage;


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

}
