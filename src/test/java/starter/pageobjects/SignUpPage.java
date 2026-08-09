package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class SignUpPage extends PageObject {

    public static final By FIRST_NAME_LABEL = By.id("first_name");
    public static final By LAST_NAME_LABEL = By.id("last_name");
    public static final By EMAIL_LABEL = By.id("email");
    public static final By PASSWORD_LABEL = By.id("password");
    public static final By CREATE_BUTTON = By.xpath("//input[@value = 'Create']");


}
