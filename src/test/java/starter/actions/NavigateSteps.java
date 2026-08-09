package starter.actions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.steps.UIInteractionSteps;
import starter.pageobjects.SaucedemoPage;

public class NavigateSteps extends UIInteractionSteps {

    SaucedemoPage saucedemoPage;

    @Step("User opens the saucedemo home page")
    public void opensTheSaucedemoPage() {
        saucedemoPage.open();
    }
}
