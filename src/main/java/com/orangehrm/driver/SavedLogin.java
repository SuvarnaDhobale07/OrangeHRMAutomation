package com.orangehrm.driver;

import com.orangehrm.config.Config;
import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;

import java.util.Set;

/**
 * Keeps the cookies of one login so that later scenarios can reuse it in their own new browser.
 * It is held in memory only and is gone when the test run ends.
 */
public final class SavedLogin {

    private static volatile Set<Cookie> cookies;

    private SavedLogin() {
    }

    /** Remembers the login of the current browser. */
    public static void save() {
        cookies = Set.copyOf(DriverFactory.get().manage().getCookies());
    }

    /** Puts the saved login into the current browser. Returns false if nobody has logged in yet. */
    public static boolean restore() {
        Set<Cookie> saved = cookies;
        if (saved == null) {
            return false;
        }
        WebDriver driver = DriverFactory.get();
        // Cookies can only be added while on the site. The icon loads fast and starts no session of its own.
        driver.get(Config.get("base.url").replace("/index.php", "/dist/favicon.ico"));
        driver.manage().deleteAllCookies();
        for (Cookie cookie : saved) {
            // No domain is set, so the browser stores it for exactly this host, as the site itself does.
            driver.manage().addCookie(new Cookie.Builder(cookie.getName(), cookie.getValue())
                    .path(cookie.getPath())
                    .isSecure(cookie.isSecure())
                    .isHttpOnly(cookie.isHttpOnly())
                    .sameSite(cookie.getSameSite())
                    .build());
        }
        return true;
    }
}
