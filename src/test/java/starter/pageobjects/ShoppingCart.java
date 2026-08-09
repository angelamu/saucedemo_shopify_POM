package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class ShoppingCart extends PageObject {

    public static final By FIRST_PRODUCT_SHOPPING_CART = By.xpath("//a[contains(@href, 'item')]");
    public static final By INPUT_QUANTITY = By.name("EST-1");
    public static final By BTN_UPDATE_CAR = By.name("updateCartQuantities");
    public static final By SUBTOTAL = By.xpath("//*[@id=\"Cart\"]/form/table/tbody/tr[3]/td[1]");
}
