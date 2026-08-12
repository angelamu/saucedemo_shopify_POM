package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Steps;
import starter.actions.GetProductStep;
import starter.pageobjects.api.ProductForApiPage;

import static java.util.Optional.empty;
import static org.hamcrest.Matchers.*;

public class GetProductForApiStepDefinitions {

    @Steps
    GetProductStep getProductStep;

    private Response response;
    ProductForApiPage productForApiPage;
    @Given("the SauceDemo store is available")
    public void the_sauce_demo_store_is_available() {

    }

    @When("I request  the list of products")
    public void i_request_the_list_of_products() {
        response = getProductStep.getAllProducts();
    }
    @Then("the response code should be {int}")
    public void the_response_code_should_be(Integer statusCode) {
        response.then().statusCode(statusCode);
    }
    @Then("the list of products should not be empty")
    public void the_list_of_products_should_not_be_empty() {
        response.then().body("products", is(not(empty())));
    }
    @Then("each product should contain a title and a price.")
    public void each_product_should_contain_a_title_and_a_price() {
        response.then().body("products", not(empty()))
                .body("products.title", everyItem(not(emptyOrNullString())))
                .body("products.variants.price", everyItem(not(emptyOrNullString())));
    }
}
