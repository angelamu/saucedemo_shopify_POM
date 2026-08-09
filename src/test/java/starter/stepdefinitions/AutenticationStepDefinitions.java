package starter.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Steps;
import starter.actions.NavigateSteps;

public class AutenticationStepDefinitions {

    @Steps
    NavigateSteps navigate;
    @Given("the user navigates to the registration page")
    public void the_user_navigates_to_the_registration_page() {
        navigate.opensTheSaucedemoPage();
    }

    @When("they complete the registration form with a valid first name, last name, email, and password")
    public void they_complete_the_registration_form_with_a_valid_first_name_last_name_email_and_password(String first_name, String last_name,String email, String password ) {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }
/*
    @Then("they should be directed to the site's home page.")
    public void they_should_be_directed_to_the_site_s_home_page() {
        // Write code here that turns the phrase above into concrete actions
        throw new io.cucumber.java.PendingException();
    }*/
}
