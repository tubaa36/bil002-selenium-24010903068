package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.pages.LoginPage;

public class GirisAdimlari {

    private LoginPage girisSayfasi;

    @Given("giriş sayfasındayım")
    public void girisSayfasindayim() {
        girisSayfasi = new LoginPage(DriverYoneticisi.driver());
        girisSayfasi.sayfayiAc();
    }

    @When("{string} kullanıcısı {string} şifresiyle giriş yaparsa")
    public void girisYaparsa(String kullanici, String sifre) {
        girisSayfasi.girisYap(kullanici, sifre);
    }

    @Then("ürünler sayfasını görmeliyim")
    public void urunlerSayfasiniGormeliyim() {
        InventoryPage urunSayfasi = new InventoryPage(DriverYoneticisi.driver());
        assertEquals("Products", urunSayfasi.sayfaBasligi());
        assertTrue(urunSayfasi.mevcutUrl().contains("inventory.html"));
    }

    @Then("{string} hata mesajını görmeliyim")
    public void hataMesajiniGormeliyim(String mesaj) {
        assertTrue(girisSayfasi.hataGorunuyorMu(), "Hata mesajı görünmüyor");
        assertTrue(girisSayfasi.hataMesaji().contains(mesaj),
                "Beklenen: " + mesaj + " / Gerçek: " + girisSayfasi.hataMesaji());
    }
}