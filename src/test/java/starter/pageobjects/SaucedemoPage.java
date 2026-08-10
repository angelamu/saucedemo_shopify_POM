package starter.pageobjects;

import net.serenitybdd.annotations.DefaultUrl;
import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

@DefaultUrl("https://sauce-demo.myshopify.com/")
public class SaucedemoPage extends PageObject {

    public static final By SIGN_UP_BUTTON = By.id("customer_register_link");
    public static final By LOGIN_BUTTON = By.id("customer_login_link");
    public static final By HOME_BUTTON = By.linkText("Home");
    public static final By FIRST_PRODUCT = By.xpath("//div[@class = 'four columns alpha']");
    public static final By SECOND_PRODUCT = By.xpath("//div[@class = 'four columns omega']");

    public static final By MY_CART_BUTTON = By.xpath("//span[@class='toggle-drawer cart desktop ']");
    public void clickSignUp() {
        find(SIGN_UP_BUTTON).click();
    }

    public void clickLogin() {
        find(LOGIN_BUTTON).click();
    }

    public void clickHome() {
        find(HOME_BUTTON).click();
    }
    public void clickFirstProduct() {
        find(FIRST_PRODUCT).click();
    }

    public void clickSecondProduct() {
        find(SECOND_PRODUCT).click();
    }

    public void clickMyCart() {
        find(MY_CART_BUTTON).click();
    }


}
