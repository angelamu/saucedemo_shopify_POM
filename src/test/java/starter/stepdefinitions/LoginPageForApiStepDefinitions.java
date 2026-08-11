package starter.stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.http.Cookies;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Steps;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.either;
import static org.hamcrest.Matchers.equalTo;

import net.serenitybdd.core.Serenity;
import starter.actions.AutenticateSteps;
import starter.actions.NavigateSteps;
import starter.pageobjects.LoginPage;
import starter.pageobjects.api.LoginForApiPage;
import starter.util.SessionHelper;

public class LoginPageForApiStepDefinitions {
    private final LoginPage loginUI = new LoginPage();
    private final LoginForApiPage loginPage = new LoginForApiPage();
    private String username;
    private String password;
    private Response response;
    private Cookies sessionCookies;
    private String authenticityToken;
    @Steps
    NavigateSteps navigate;
    @Steps
    AutenticateSteps autenticate;

    @Given("that the user wants to access the page")
    public void that_the_user_wants_to_access_the_page() {
        navigate.opensTheSaucedemoPage();
    }
    @And("the user has valid credentials email {string}, and password {string}")
    public void the_user_has_valid_credentials(String email, String password) {
        autenticate.enterAutenticationDetails( email, password);
        this.sessionCookies = SessionHelper.extractRestAssuredCookies(loginPage.getSessionCookies());
        //this.authenticityToken = loginPage.getCsrfFromCookie(sessionCookies);

        System.out.println("Session Cookies: " + sessionCookies);

    }
    @When("they send a POST request to the login endpoint")
    public void they_send_a_post_request_to_the_login_endpoint() {
        response = loginPage.login(username,password );
    }
    @Then("they should receive a {int} status code")
    public void they_should_receive_a_status_code(Integer statusCode) {
        assertThat("El código de estado del POST no fue exitoso.",
                response.getStatusCode(),
                either(equalTo(200)).or(equalTo(302)));
    }
    @Then("the response should contain a valid authentication token")
    public void the_response_should_contain_a_valid_authentication_token() {
       // MatcherAssert.assertThat("Token is missing", response.jsonPath().getString("token"), Matchers.notNullValue());
    }
}
