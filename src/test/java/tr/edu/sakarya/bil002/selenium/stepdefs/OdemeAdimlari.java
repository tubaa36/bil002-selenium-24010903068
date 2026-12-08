package tr.edu.sakarya.bil002.selenium.stepdefs;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import tr.edu.sakarya.bil002.selenium.pages.CartPage;
import tr.edu.sakarya.bil002.selenium.pages.CheckoutPage;

public class OdemeAdimlari {

    private CheckoutPage odemeSayfasi;

    @When("ödeme adımına geçerse")
    public void odemeAdiminaGecerse() {
        new CartPage(DriverYoneticisi.driver()).odemeyeGec();
        odemeSayfasi = new CheckoutPage(DriverYoneticisi.driver());
    }

    @When("{string} adı, {string} soyadı ve {string} posta koduyla bilgilerini girip devam ederse")
    public void bilgilerniGiripDevamEderse(String ad, String soyad, String postaKodu) {
        odemeSayfasi.bilgileriDoldur(ad, soyad, postaKodu);
        odemeSayfasi.devamEt();
    }

    @When("siparişi tamamlarsa")
    public void siparisiTamamlarsa() {
        odemeSayfasi.siparisiTamamla();
    }

    @Then("siparişin tamamlandığını görmeliyim")
    public void siparisinTamamlandiginiGormeliyim() {
        assertEquals("Thank you for your order!", odemeSayfasi.tamamlanmaMesaji());
    }

    @Then("ödeme formunda {string} uyarısını görmeliyim")
    public void odemeFormundaUyariyiGormeliyim(String uyari) {
        assertTrue(odemeSayfasi.hataMesaji().contains(uyari),
                "Beklenen: " + uyari + " / Gerçek: " + odemeSayfasi.hataMesaji());
    }
}