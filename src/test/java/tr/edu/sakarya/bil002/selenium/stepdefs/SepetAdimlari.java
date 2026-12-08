package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.InventoryPage;
import tr.edu.sakarya.bil002.selenium.pages.LoginPage;

public class SepetAdimlari {

    private InventoryPage urunSayfasi;
    private CartPage sepetSayfasi;

    @Given("giriş yapmış bir kullanıcıyım")
    public void girisYapmisBirKullaniciyim() {
        LoginPage girisSayfasi = new LoginPage(DriverYoneticisi.driver());
        girisSayfasi.sayfayiAc();
        girisSayfasi.girisYap("standard_user", "secret_sauce");
        urunSayfasi = new InventoryPage(DriverYoneticisi.driver());
        assertEquals("Products", urunSayfasi.sayfaBasligi());
    }

    @When("{string} ürününü sepete eklerse")
    public void urunuSepeteEklerse(String urunAdi) {
        urunSayfasi.urunuSepeteEkle(urunAdi);
    }

    @When("sepet sayfasına giderse")
    public void sepetSayfasinaGiderse() {
        urunSayfasi.sepeteGit();
        sepetSayfasi = new CartPage(DriverYoneticisi.driver());
    }

    @Then("sepet simgesinde {int} ürün görmeliyim")
    public void sepetSimgesindeUrunGormeliyim(int adet) {
        assertEquals(adet, urunSayfasi.sepetRozetiSayisi());
    }

    @Then("sepet sayfasında {string} ürününü görmeliyim")
    public void sepetSayfasindaUrunuGormeliyim(String urunAdi) {
        assertTrue(sepetSayfasi.urunAdlari().contains(urunAdi),
                "Sepette beklenen ürün yok: " + urunAdi);
    }

    @Then("sepet boş olmalı")
    public void sepetBosOlmali() {
        assertTrue(sepetSayfasi.urunAdlari().isEmpty(), "Sepet boş değil");
    }
}