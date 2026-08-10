package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import org.hamcrest.MatcherAssert;
import starter.actions.AddProduct;
import starter.actions.FillOutTheForm;
import starter.actions.NavigateSteps;

import static net.serenitybdd.core.Serenity.getDriver;

public class AutenticationStepDefinitions {

    @Steps
    NavigateSteps navigate;

    @Steps
    FillOutTheForm fillOutTheForm;
    @Given("the user navigates to the registration page")
    public void the_user_navigates_to_the_registration_page() {
        navigate.opensTheSaucedemoPage();
    }

    @When("they complete the registration form with a valid first name {string}, last name {string}, email {string}, and password {string}")
    public void they_complete_the_registration_form_with_a_valid_first_name_last_name_email_and_password(String first_name, String last_name,String email, String password ) {
       fillOutTheForm.fillInFields( first_name,last_name,email, password);
    }

    @Then("they should be directed to the site's home page.")
    public void they_should_be_directed_to_the_site_s_home_page() {
        MatcherAssert.assertThat("The user is  redirected to the home page.",
                getDriver().getCurrentUrl(), org.hamcrest.Matchers.containsString("https://sauce-demo.myshopify.com/"));
    }
}
