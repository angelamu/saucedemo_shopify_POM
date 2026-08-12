package starter.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Cookies;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.core.Serenity;
import org.openqa.selenium.Cookie;
import starter.actions.AddProduct;
import starter.actions.AutenticateSteps;
import starter.actions.MakeCheckout;
import starter.actions.NavigateSteps;
import starter.pageobjects.LoginPage;
import starter.pageobjects.ShoppingCart;
import starter.pageobjects.api.LoginForApiPage;
import starter.util.SessionHelper;

import java.sql.DriverManager;
import java.util.List;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;

public class AddProductStepDefinitions {

    private final LoginForApiPage loginPageApi = new LoginForApiPage();
    ShoppingCart shopingCart;

    @Steps
    NavigateSteps navigate;

    @Steps
    AutenticateSteps autenticate;

    @Steps
    AddProduct addProduct;

    @Steps
    MakeCheckout  makeCheckout;

    @Given("Juan wants to make a purchase")
    public void juan_wants_to_makea_purchase() {
        navigate.opensTheSaucedemoPage();
    }

    @When("he authenticates on the page using a email {string}, and password {string}")
    public void he_authenticates_on_the_page_using_a_email_and_password(String email, String password) {
        autenticate.enterAutenticationDetails(email, password);
    }
    @And("he add products to the shopping car")
    public void he_add_products_to_the_shopping_car() {
        addProduct.addProductToCar();
    }
    @When("he fills out the delivery form in checkout pais {string}, first name {string}, last name {string}, company {string}, address {string}, ciudad {string}, provincia {string}")
    public void he_fills_out_the_delivery_form_in_checkout_pais_first_name_last_name_company_shopify_address_carrera_ciudad_medellin_provincia_antioquia(String pais , String first_name, String last_name , String company, String  address, String ciudad, String provincia ) {
        makeCheckout.fillDeliveryForm(pais, first_name, last_name, company, address, ciudad, provincia);
    }
    @Then("he should see the products in the car {string}, {string}")
    public void he_should_see_the_products_in_the_car(String producto1, String producto2) { List<String> expectedProducts = List.of(producto1, producto2);
        List<String> actualProducts = shopingCart.captureProducts();
        for (String expectedProduct : expectedProducts) {
            if (!actualProducts.contains(expectedProduct)) {
                throw new RuntimeException("El producto esperado no está en la lista: " + expectedProduct);
            }
        }
    }

}
