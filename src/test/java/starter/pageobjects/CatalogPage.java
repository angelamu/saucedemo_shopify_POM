package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

public class CatalogPage extends PageObject {

    public static final By FIRST_PRODUCT = By.xpath("//*[@id=\"Catalog\"]/table/tbody/tr[2]/td[1]/a");
    public static final By BTN_ADD_TO_CART = By.className("Button");

}

