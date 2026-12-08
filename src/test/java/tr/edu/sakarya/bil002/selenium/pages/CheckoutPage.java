package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * saucedemo.com ödeme adımları: bilgi formu, özet ve sipariş tamamlama.
 */
public class CheckoutPage extends BasePage {

    private static final By AD = By.id("first-name");
    private static final By SOYAD = By.id("last-name");
    private static final By POSTA_KODU = By.id("postal-code");
    private static final By DEVAM_DUGMESI = By.id("continue");
    private static final By BITIR_DUGMESI = By.id("finish");
    private static final By HATA_MESAJI = By.cssSelector("[data-test='error']");
    private static final By TAMAMLANDI_BASLIGI = By.className("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public void bilgileriDoldur(String ad, String soyad, String postaKodu) {
        yaz(AD, ad);
        yaz(SOYAD, soyad);
        yaz(POSTA_KODU, postaKodu);
    }

    public void devamEt() {
        tikla(DEVAM_DUGMESI);
    }

    public void siparisiTamamla() {
        tikla(BITIR_DUGMESI);
    }

    public String hataMesaji() {
        return metinAl(HATA_MESAJI);
    }

    public String tamamlanmaMesaji() {
        return metinAl(TAMAMLANDI_BASLIGI);
    }
}