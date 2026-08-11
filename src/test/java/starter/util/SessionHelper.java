package starter.util;

import io.restassured.http.Cookies;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;


public class SessionHelper {

    public static Cookies extractRestAssuredCookies(Set<org.openqa.selenium.Cookie> seleniumCookies) {
        List<io.restassured.http.Cookie> restAssuredCookieList = new ArrayList<>();

        for (org.openqa.selenium.Cookie seleniumCookie : seleniumCookies) {
            io.restassured.http.Cookie apiCookie = new io.restassured.http.Cookie.Builder(seleniumCookie.getName(), seleniumCookie.getValue())
                    .setDomain(seleniumCookie.getDomain())
                    .setPath(seleniumCookie.getPath())
                    .setExpiryDate(seleniumCookie.getExpiry())
                    .setSecured(seleniumCookie.isSecure())
                    .setHttpOnly(seleniumCookie.isHttpOnly())
                    .build();
            restAssuredCookieList.add(apiCookie);
        }

        return new Cookies(restAssuredCookieList);

    }
}
