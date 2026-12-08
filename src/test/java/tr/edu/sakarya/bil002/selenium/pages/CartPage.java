package tr.edu.sakarya.bil002.selenium.pages;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

/**
 * saucedemo.com sepet sayfası.
 */
public class CartPage extends BasePage {

    private static final By SAYFA_BASLIGI = By.className("title");
    private static final By URUN_ADLARI = By.className("inventory_item_name");
    private static final By ODEME_DUGMESI = By.cssSelector("[data-test='checkout']");

    public CartPage(WebDriver driver) {
        super(driver);
    }

    public String sayfaBasligi() {
        return metinAl(SAYFA_BASLIGI);
    }

    public List<String> urunAdlari() {
        gorunenElement(SAYFA_BASLIGI);
        List<WebElement> elemanlar = driver.findElements(URUN_ADLARI);
        return elemanlar.stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public void odemeyeGec() {
        tikla(ODEME_DUGMESI);
    }
}