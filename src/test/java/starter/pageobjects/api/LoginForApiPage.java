package starter.pageobjects.api;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
public class LoginForApiPage {
    private static final String BASE_URL = "https://sauce-demo.myshopify.com/";

        public Response login(String username, String password) {
            return given()
                    .baseUri(BASE_URL)
                    .header("Content-Type", "application/json")
                    .body("{\"username\": \"" + username + "\", \"password\": \"" + password + "\"}")
                    .when()
                    .post("account/login")
                    .then()
                    .extract()
                    .response();
        }
}

