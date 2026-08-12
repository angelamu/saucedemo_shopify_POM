package starter.actions;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.steps.UIInteractionSteps;
import starter.pageobjects.SaucedemoPage;
import starter.pageobjects.SignUpPage;

public class FillOutTheForm extends UIInteractionSteps {

    SignUpPage signUpPage;
    SaucedemoPage saucedemoPage;

    @Step("they complete the registration form with a valid first name, last name, email, and password'")
    public void fillInFields(String first_name, String last_name, String email, String password) {
        saucedemoPage.clickSignUp();
        signUpPage.enterFirstName(first_name);
        signUpPage.enterLastName(last_name);
        signUpPage.enterEmail(email);
        signUpPage.enterPassword(password);
        signUpPage.clickCreateButton();
    }


}
