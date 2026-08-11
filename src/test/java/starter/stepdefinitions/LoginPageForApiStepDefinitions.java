package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import starter.pageobjects.api.LoginForApiPage;

public class LoginPageForApiStepDefinitions {
    private final LoginForApiPage loginPage = new LoginForApiPage();
    private Response response;
    @Given("the user has valid credentials")
    public void the_user_has_valid_credentials() {
        // Write code here that turns the phrase above into concrete actions
       // throw new io.cucumber.java.PendingException();
    }
    @When("they send a POST request to the login endpoint")
    public void they_send_a_post_request_to_the_login_endpoint() {
        String username = "pruebamonarca01@gmail.com";
        String password = "Shopify";
        response = loginPage.login(username, password);
    }
    @Then("they should receive a {int} status code")
    public void they_should_receive_a_status_code(Integer statusCode) {
        MatcherAssert.assertThat("Unexpected status code", response.getStatusCode(), Matchers.equalTo(statusCode));
    }
    @Then("the response should contain a valid authentication token")
    public void the_response_should_contain_a_valid_authentication_token() {
        MatcherAssert.assertThat("Token is missing", response.jsonPath().getString("token"), Matchers.notNullValue());
    }
}
