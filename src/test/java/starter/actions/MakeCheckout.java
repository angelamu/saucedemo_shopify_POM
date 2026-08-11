package starter.actions;

import net.serenitybdd.annotations.Step;
import starter.pageobjects.ShoppingCart;

public class MakeCheckout {
    ShoppingCart shopincart;

    @Step("he fills out the delivery form in checkout pais {string}, first name {string}, last name {string}, company {string}, address {string},ciudad {string}, provincia {string}")
    public void fillDeliveryForm(String pais , String first_name, String last_name , String company, String  address, String ciudad, String provincia) {
        shopincart.clickBtnToChecKout();
        shopincart.clickBtnMyCart();
        shopincart.enterFirst_name(first_name);
        shopincart.enterLast_name(last_name);
        shopincart.enterCompany(company);
        shopincart.enterAddress(address);
        shopincart.enterCity(ciudad);
        shopincart.enterProvincia(provincia);
        shopincart.recargarCarrito();
        shopincart.captureProducts();
       //shopincart.validateProducts("Striped top", "Grey jacket");

    }
}
