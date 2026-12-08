package tr.edu.sakarya.bil002.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * saucedemo.com ürün listesi sayfası.
 */
public class InventoryPage extends BasePage {

    private static final By SAYFA_BASLIGI = By.className("title");
    private static final By SEPET_ROZETI = By.className("shopping_cart_badge");
    private static final By SEPET_BAGLANTISI = By.className("shopping_cart_link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String sayfaBasligi() {
        return metinAl(SAYFA_BASLIGI);
    }

    public void urunuSepeteEkle(String urunAdi) {
        By ekleDugmesi = By.xpath(
                "//div[contains(@class,'inventory_item_name') and normalize-space()='" + urunAdi + "']"
                        + "/ancestor::div[@data-test='inventory-item']//button");
        tikla(ekleDugmesi);
    }

    public int sepetRozetiSayisi() {
        return Integer.parseInt(metinAl(SEPET_ROZETI));
    }

    public void sepeteGit() {
        tikla(SEPET_BAGLANTISI);
    }
}