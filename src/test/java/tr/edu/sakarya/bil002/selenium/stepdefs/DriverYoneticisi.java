package tr.edu.sakarya.bil002.selenium.stepdefs;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Chrome tarayıcısını başlatır ve kapatır. -Dheadless=true ile ekransız (headless) çalışır.
 */
public final class DriverYoneticisi {

    private static WebDriver driver;

    private DriverYoneticisi() {
    }

    public static void baslat() {
        ChromeOptions secenekler = new ChromeOptions();
        if (Boolean.parseBoolean(System.getProperty("headless", "false"))) {
            secenekler.addArguments("--headless=new");
        }
        secenekler.addArguments("--window-size=1920,1080");

        Map<String, Object> tercihler = new HashMap<>();
        tercihler.put("credentials_enable_service", false);
        tercihler.put("profile.password_manager_enabled", false);
        tercihler.put("profile.password_manager_leak_detection", false);
        secenekler.setExperimentalOption("prefs", tercihler);

        driver = new ChromeDriver(secenekler);
    }

    public static WebDriver driver() {
        return driver;
    }

    public static void kapat() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }
}