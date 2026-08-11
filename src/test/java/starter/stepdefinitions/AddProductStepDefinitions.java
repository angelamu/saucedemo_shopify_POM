package starter.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.http.Cookies;
import net.serenitybdd.annotations.Steps;
import starter.actions.AddProduct;
import starter.actions.AutenticateSteps;
import starter.actions.NavigateSteps;
import starter.pageobjects.LoginPage;
import starter.util.SessionHelper;

import java.sql.DriverManager;

import static org.assertj.core.api.Assertions.assertThat;

public class AddProductStepDefinitions {

    @Steps
    NavigateSteps navigate;

    @Steps
    AutenticateSteps autenticate;

    @Steps
    AddProduct addProduct;
    private Cookies sessionCookies;
    LoginPage loginPage;

    @Given("Juan wants to make a purchase")
    public void juan_wants_to_makea_purchase() {
        navigate.opensTheSaucedemoPage();
    }

    @When("he authenticates on the page using a email {string}, and password {string}")
    public void he_authenticates_on_the_page_using_a_email_and_password(String email, String password) {
        autenticate.enterAutenticationDetails( email, password);

    }
    @And("he add products to the shopping car")
    public void he_add_products_to_the_shopping_car() {
        addProduct.addProductToCar();
    }

    @Then("he should see the products in the car")
    public void he_should_see_the_products_in_the_car() {
        assertThat(addProduct.getProductsResults()).anyMatch(title -> title.contains("EST-1"));
    }

}
