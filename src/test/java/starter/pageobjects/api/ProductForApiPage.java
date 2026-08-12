package starter.pageobjects.api;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;


public class ProductForApiPage {
    public static final String BASE_URL = "https://sauce-demo.myshopify.com";
    public static final String GET_PRODUCTS = "/products.json";

    /**
     * Obtiene los detalles de un producto específico mediante su handle (slug).
     * @param productHandle Identificador de texto del producto (ej: 'sauce-demo-t-shirt')
     * @return Objeto Response con el detalle del producto.
     */
    @Step("Obtener detalle del producto con handle: {0}")
    public Response getProductByHandle(String productHandle) {
        return SerenityRest.given()
                .baseUri(BASE_URL)
                .contentType(ContentType.JSON)
                .header("Accept", "application/json")
                .pathParam("handle", productHandle)
                .when()
                .get("/products/{handle}.json");
    }


}

