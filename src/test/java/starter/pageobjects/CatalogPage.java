package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CatalogPage extends PageObject {

    public static final By BTN_ADD_TO_CART = By.xpath("//input[@value = 'Add to Cart']");
    public static final By CARTCOUNTBADGE = By.xpath("//span[@class = 'count']");
    private WebDriver driver;


    public void clickBtnAddToCar() {
        find(BTN_ADD_TO_CART).click();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        //wait.until(ExpectedConditions.visibilityOfElementLocated(CARTCOUNTBADGE));
        wait.until(ExpectedConditions.not(
                ExpectedConditions.textToBe(CARTCOUNTBADGE, "0")
        ));

    }
}



g.openqa.selenium.By;
        import org.openqa.selenium.WebDriver;
        import org.openqa.selenium.WebElement;
        import org.openqa.selenium.support.ui.ExpectedCondition;
        import org.openqa.selenium.support.ui.WebDriverWait;

        import java.time.Duration;

public void waitForElementToBeHidden(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until((ExpectedCondition<Boolean>) d -> {
        WebElement element = d.findElement(By.id("cart-animation"));
        return "none".equals(element.getCssValue("display"));



