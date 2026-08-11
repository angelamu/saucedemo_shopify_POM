package starter.pageobjects;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;

import java.time.Duration;

public class ShoppingCart extends PageObject {

    public static final By CHECK_OUT_BTN = By.xpath("//input[@value='Check Out']");
    public static final By CHECKOUT_MY_CART_BTN = By.xpath("//input[@id='checkout']");

    public static final By COUNTRY_SELECT = By.name("countryCode");
    public static final By FIRST_NAME_INPUT = By.name("firstName");
    public static final By LAST_NAME_INPUT = By.name("lastName");
    public static final By COMPANY= By.name("company");
    public static final By ADDRESS= By.name("address1");
    public static final By APARTMENT= By.name("address2");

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
    public void recargarYComprobarCarrito(String productoEsperado) {
        // Recargar la página
        getDriver().navigate().refresh();

        // Esperar a que el carrito se actualice
        waitForCondition()
                .withTimeout(Duration.ofSeconds(10))
                .pollingEvery(Duration.ofMillis(500))
                .until(driver -> find(By.id("cart-items")).isVisible());

        // Validar que el producto esperado está en el carrito
        String carritoContenido = find(By.id("cart-items")).getText();
        if (!carritoContenido.contains(productoEsperado)) {
            throw new RuntimeException("El producto esperado no está en el carrito: " + productoEsperado);
        }
    }
}
