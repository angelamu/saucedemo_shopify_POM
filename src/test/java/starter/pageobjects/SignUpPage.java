package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage extends PageObject {


    private final WebDriver driver;
    private final WebDriverWait wait;
    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }
    public static final By FIRST_NAME_FIELD = By.name("customer[first_name]");
    public static final By LAST_NAME_FIELD = By.name("customer[last_name]");;
    public static final By EMAIL_FIELD = By.name("customer[email]");
    public static final By PASSWORD_FIELD = By.name("customer[password]");
    public static final By CREATE_BUTTON = By.xpath("//input[@value = 'Create']");


    public void enterFirstName(String firstName) {
        find(FIRST_NAME_FIELD).sendKeys(firstName);
    }
    public void enterLastName(String lastName) {
        find(LAST_NAME_FIELD).sendKeys(lastName);
    }
    public void enterEmail(String email) {
        find(EMAIL_FIELD).sendKeys(email);
    }

    public void enterPassword(String password) {
        find(PASSWORD_FIELD).sendKeys(password);
    }

    public void clickCreateButton() {
        find(CREATE_BUTTON).click();
    }


}
