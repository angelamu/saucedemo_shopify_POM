package starter.actions;

import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;

public class GetProductStep {
    public static final String BASE_URL = "https://sauce-demo.myshopify.com";
    public static final String GET_PRODUCTS = "/products.json";
    @Step("Obtener el catálogo completo de productos")
    public Response getAllProducts() {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .when()
                .get(GET_PRODUCTS);
    }
}
