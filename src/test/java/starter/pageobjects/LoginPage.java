package starter.pageobjects;

import org.htmlunit.jetty.util.security.Password;
import org.openqa.selenium.By;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.util.Set;

public class LoginPage extends PageObject {

    public static final By EMAIL_FIELD = By.name("customer[email]");
    public static final By PASSWORD = By.name("customer[password]");
    public static final By SIG_IN_BUTTON = By.xpath("//input[@value = 'Sign In']");

    public void enterEmail(String email) {
        find(EMAIL_FIELD).sendKeys(email);
    }

    public void enterPassword(String password) {
        find(PASSWORD).sendKeys(password);
    }

    public void clickSigIn() {
        find(SIG_IN_BUTTON).click();
    }

}
