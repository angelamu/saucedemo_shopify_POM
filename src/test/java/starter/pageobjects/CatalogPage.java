package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.regex.Pattern;

public class CatalogPage extends PageObject {

    public static final By BTN_ADD_TO_CART = By.xpath("//input[@value = 'Add to Cart']");
    public static final By CARTCOUNTBADGE = By.xpath("//span[@id= 'cart-target-desktop']");
    private WebDriver driver;


    public void clickBtnAddToCar() {
        find(BTN_ADD_TO_CART).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        waitForCondition().until(
                d -> !find(CARTCOUNTBADGE).getText().trim().equals("0") &&
                        !find(CARTCOUNTBADGE).getText().trim().isEmpty()
        );
    }
}







