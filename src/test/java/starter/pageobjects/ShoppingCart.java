package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ShoppingCart extends PageObject {

    public static final By CHECK_OUT_BTN = By.xpath("//input[@value='Check Out']");
    public static final By CHECKOUT_MY_CART_BTN = By.xpath("//input[@id='checkout']");

    public static final By COUNTRY_SELECT = By.name("countryCode");
    public static final By FIRST_NAME_INPUT = By.name("firstName");
    public static final By LAST_NAME_INPUT = By.name("lastName");
    public static final By COMPANY= By.name("company");
    public static final By ADDRESS= By.name("address1");
    public static final By APARTMENT= By.name("address2");
    public static final By PRODUCT_LIST = By.xpath("//div[@role='table']//div[contains(@class, '_1fragem5u _1fragemws dDm6x')]");

    public static final By CITY= By.name("city");
    public static final By PROVINCIA= By.name("zone");

    public void clickBtnToChecKout() {
        find(CHECK_OUT_BTN).click();
    }
    public void clickBtnMyCart() {
        find(CHECKOUT_MY_CART_BTN).click();
    }

    public void enterFirst_name(String first_name) {
        find(FIRST_NAME_INPUT).sendKeys(first_name);
    }

    public void enterLast_name(String last_name) {
        find(LAST_NAME_INPUT).sendKeys(last_name);
    }
    public void enterCompany(String company) {
        find(COMPANY).sendKeys(company);
    }
    public void enterAddress(String address) {
        find(ADDRESS).sendKeys(address);
    }
    public void enterApartment(String apartment) {
        find(APARTMENT).sendKeys(apartment);
    }
    public void enterCity(String city) {
        find(CITY).sendKeys(city);
    }
    public void enterProvincia(String provincia) {
        find(PROVINCIA).sendKeys(provincia);
    }

    public void setCountrySelect(String country) {
        find(COUNTRY_SELECT).click();
    }
    public void recargarCarrito() {

        getDriver().navigate().refresh();

        waitForCondition()
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(driver -> find(PRODUCT_LIST ).isVisible());
    }
    public List<String> captureProducts() {

        List<String> productNames = findAll(PRODUCT_LIST).stream()
                .map(element -> element.getText().trim())
                .flatMap(text -> List.of(text.split("\\R")).stream())
                .map(String::trim)
                .filter(line -> !line.isEmpty())
                .distinct()
                .collect(Collectors.toList());

        return productNames;

    }

    public void validateProducts(List<String> expectedProducts) {
        List<String> actualProducts = captureProducts();

        for (String expectedProduct : expectedProducts) {
            if (!actualProducts.contains(expectedProduct)) {
                throw new RuntimeException("El producto esperado no está en la lista: " + expectedProduct);
            }
        }
    }
}
