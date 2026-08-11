package starter.pageobjects.api;
import io.restassured.response.Response;
import org.openqa.selenium.Cookie;
import java.util.Set;
import static io.restassured.RestAssured.given;
import static net.thucydides.core.webdriver.ThucydidesWebDriverSupport.getDriver;

public class LoginForApiPage {

    private static final String BASE_URL = "https://sauce-demo.myshopify.com/";


        public Response login(String username, String password) {
            return given()
                    .baseUri(BASE_URL)
                    .header("accept", "text/html,application/xhtml+xml,application/xml;q=0.9,image/avif,image/webp,image/apng,*/*;q=0.8,application/signed-exchange;v=b3;q=0.7")
                    .header("accept-language", "es-US,es-419;q=0.9,es;q=0.8,en;q=0.7")
                    .header("cache-control", "max-age=0")
                    .header("content-type", "application/x-www-form-urlencoded")
                    .header("priority", "u=0, i")
                    .header("sec-ch-ua-mobile", "?0")
                    .header("sec-ch-ua-platform", "\"macOS\"")
                    .header("sec-fetch-dest", "document")
                    .header("sec-fetch-mode", "navigate")
                    .header("sec-fetch-site", "same-origin")
                    .header("sec-fetch-user", "?1")
                    .header("upgrade-insecure-requests", "1")
                    .formParam("utf8", "✓")
                    .formParam("customer[email]", username)
                    .formParam("customer[password]", password)
                    .formParam("login_with_shop[analytics_trace_id]", "ac71fd65-54be-4431-97ae-1abc6d8ccd0b")
                    .formParam("h-captcha-response", "P1_eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.haJwZACjZXhwzmp6TkqncGFzc2tlecUHd3ac6MNMb1sdNCg9Zt2jUrgvKB8dBsyuOYT-mxM7ffOU4Hi80oRnN9kT_AkKb-Yeuz05XVPKNE_S_pnRDbVsHlppNzOhAphlX_DeQW1COUt77anhEOkk2vaJCr_DKwRsszUAeI0DodmOmWkdvC2ozMkKLUheRpAUJrw7nBz6JYp2AFf27A3qpiDjq-qQKLwfNv7TcyuSI-hlNW-unUE3XJLwqEnHA9omm7lwChkGuarES2rgn9jbCFKTWx-xNuSrzhRba_Mj03MTO9zdINAAcYtjF49vXjVhhFyGvo5Jnc2uoz0MsFciehZVSEBanBX2OiM6hegUhk0xBv2EXDVYuBd-yLR7SQeZ9x8lVnEQMZ7xEhunY0WBQm6Efemo-uj7K3m-X8dYa-wtgJmmMe4iMxHzWaFLUSWW5IsinytP6_pRrY259inXpCQoz_NyMxlGSFx6OhpQ-cPqPSAgUSO6MXOrgie4Mgi0ijTSFDrlL1clXmW4aHQzFQlFOZuuGUWhhzK7JZuS2XKbze5hWUDjeqFwIJwQDnE45jqZcxyDXvrLw8ZfAuJEopQoK4u2w2sH7AiXYjFW7UaChyM8uJtxdLGcZy2jlqHzP3lv_e9RGXENQG4T_MVAgu5i14XjRYusT_wOjUw3-6v2n3rrafOCBoH-YXv7hefawJ70oYpakKOBpHpQ-j_X_AAA3AVxOsJ9ZeXN9SYVeciV7f2higJtZUneUwlVi-6TInW5Z9tQFk84u06d0lxJvC-bcn5dT1-QJ9BX57kIhFsQfeaNjx1zJWeXVAvys3n0dMgwL47G_nnsOvg7weB2jE9NhfNQO5cB6tjANjR6s_MhOFZqGavSPCxg7hXOeoXI11LcqxyUS_8INyW46RBTAtKqGQHHlTur0Eav3Ticzx_EyhIS1ytVyHGkU3lKDnS6ISkLAvbnJTGGFkzC-w7xfJu6jqJGmuLfJdHDVMrGk4FMrSIX6R4Pa-gP18kE4WNOPhQcSPggXFxaUzWHhS2h-vlqFgzyKa7wUda0WKyNMUUbPqV-IoYFgiN1r49PAGDpaH8aKWGFj7U8n2JMe59PxI5uzAE88b9xdL2SaYPS3FM3tlJQEFlwkGQcjPHeHFENtVwmOgXjWC_9BFnzKKVczD4OJe5eCeG2k1IeO8mNZmiNEigWpnNA6nhrag6KwqTKRxWzTWezzM28OAPB5Di52yJJdpJR_GLdmYixv6Q2c7IWuHTYrjjSPa2HKxh270M4ZGKnQKJOQxe5sbS9Hx0XtjquuRRTCU8Av5eTP5N3CM-n40l_8ALpl4nmnqLReBOcd7jMHhqze3tAcTOXio2SveJC_d6Bw8w-awPN9cMCfAWmw74_GRZHK40TNL3oCXYAFox6rEpQ4woGcFWDuUWsGTQc7D_jbN-OKOZg-gZsT_BLrFeLO-A39KPtIXXWI7N9f-T6jMV83R7nzh4kwxiwHsWPKBXld-xNUgxQ4ZgE7FvpzJQ1_b5OC8WQWuYf6JrLaSQcdPt8kCZCD6PDsKD898jwP8WCR3PVI2C76OphTTkn3lV8xIcYCVIh0lMAdOsfg9bJTDvKdWJIDGDM7535j1CTBOzt_ObKZpbVWpbuqQxV27LDxDPl5-x-UXxSNjPfdbs2WkgYCCYLi1VXRrRrDQp1ggBRO5N1pNvXsNJFOVfGzyioeLWYcYPl0rfv8AcKfBoG0K7qFS-feC4NKisPICt4p7Aud91lNqvVgTC23GTrIYlDxHEKsTcdSXofrZisaukipN9NE73Gwix8UfR_fBKnBddvExMa0QRO2Cmgt-bcfOceN_06e-l9-YbxUBP95XzZ70aWxCTet4f_ilak3nf9cnFTm0ajCgWdlO3iHZeQ1SZH6SZb3HaDwunteXPAm7C3QkyPJE02h2CmVICj3l280zF30FZJ14Jfsmd9tR2PUQZXmCQDtAAzX5SAesAvQJBMKzHCpP95a2uW_bmx6lRSEPkUHWbxsO_Ejx1BFPmZVYNvUigQWqyKscBpM_5qqstut9Epi29SNe2gGwpQhyLLEQZ0FkkypzOwYpjPseyK02_0hJ8axew2HR_2h5-SVdqDjS4UbfW3K50wopQs6JZO_Cxq0iqTbXPI0thyor1K2iuUYVpyfqH4KnbwO6c9pJ2bqeLVJN8YKqdVsilIiAYBeJq7a9G00rWU2RXQSPGSm6vMUHlEe6JkrlLvWHgdPl9m2EGhobYS1douM_hxjorDZe1ogaE9OsrJxtQjBZPD9w7bj_Wn2gQE4OnO8cdascHWxU4BmWD17ngHwO_H4cCk_Uod8vgv5aVbBBsZo70ArGXy5M2AH09opcnRKKlUNEB7QRDl7NFCR8jklutdLtCAwWMaYNG78flw2-_KBhEy_RIcx_h2GhNTDaCwLgyGnWqjKO_pROEP1oFTU92xrk_vTjk2jmS2hx1Qhh9T0fVAKYmCnl7liQks0p3BFcsrcNLzncfHUx3m8aHpOUd6q-eDljmQ1i9_a8vVqSHNdg6a4h5NudJ6AfpzArr-KX6su1S_wrJGNa2Y7q7UZzrRjqJrcqcyMzFiM2UzqHNoYXJkX2lkzsks02o.XOyskRQO8a7qIqHqhD0Ky4O1t--uJLagPlMSu8YVZlw")
                    .when()
                    .post("/account/login")
                    .then()
                    .extract()
                    .response();

        }

        public Response getProducts(String token) {
        return given()
                .baseUri(BASE_URL)
                .when()
                .get("api/products")
                .then()
                .extract()
                .response();
    }
    public Set<Cookie> getSessionCookies() {

        return getDriver().manage().getCookies();
    }
/*
    public String getCsrfFromCookie(Set<Cookie> cookies) {
        for (Cookie cookie : cookies) {
            if ("authenticity_token".equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        throw new RuntimeException("Authenticity token not found in cookies");
    }*/
}




