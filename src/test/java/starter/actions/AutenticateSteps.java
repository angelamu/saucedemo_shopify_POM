package starter.actions;

import io.cucumber.java.en.When;
import net.serenitybdd.annotations.Step;
import starter.pageobjects.LoginPage;
import starter.pageobjects.SaucedemoPage;

public class AutenticateSteps {

    SaucedemoPage saucedemoPage;
    LoginPage loginPage;

    @Step("he authenticates on the page using a email {string},  and password {string}")
    public void enterAutenticationDetails(String email, String password) {
        saucedemoPage.clickLogin();
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickSigIn();
        saucedemoPage.clickHome();
    }
}
