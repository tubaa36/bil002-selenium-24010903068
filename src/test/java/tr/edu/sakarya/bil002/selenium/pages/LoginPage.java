package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * saucedemo.com giriş sayfası.
 */
public class LoginPage extends BasePage {

    private static final String ADRES = "https://www.saucedemo.com";

    private static final By KULLANICI_ADI = By.id("user-name");
    private static final By SIFRE = By.id("password");
    private static final By GIRIS_DUGMESI = By.id("login-button");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void sayfayiAc() {
        driver.get(ADRES);
        gorunenElement(GIRIS_DUGMESI);
    }

    public void girisYap(String kullanici, String sifre) {
        yaz(KULLANICI_ADI, kullanici);
        yaz(SIFRE, sifre);
        tikla(GIRIS_DUGMESI);
    }

    public String hataMesaji() {
        return metinAl(HATA_MESAJI);
    }

    public boolean hataGorunuyorMu() {
        return gorunurMu(HATA_MESAJI);
    }
}