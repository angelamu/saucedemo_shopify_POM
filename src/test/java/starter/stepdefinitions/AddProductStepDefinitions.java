package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import starter.actions.AddProduct;
import starter.actions.NavigateSteps;

import static org.assertj.core.api.Assertions.assertThat;
/*
public class AddProductStepDefinitions {

    @Steps
    NavigateSteps navigate;

    @Steps
    AddProduct addProduct;

    @Given("Juan wants to make a purchase")
    public void juan_wants_to_makea_purchase() {
        navigate.opensTheSaucedemoPage();
    }

    @When("he add products to the shopping car")
    public void he_add_products_to_the_shopping_car() {
        addProduct.addFish();
    }

    @Then("he should see the products in the car")
    public void he_should_see_the_products_in_the_car() {
        assertThat(addProduct.getProductsResults()).anyMatch(title -> title.contains("EST-1"));
    }

}
*/