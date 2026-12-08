package tr.edu.sakarya.bil002.selenium.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Tüm sayfa sınıflarının ortak tabanı. Bekleme işlemleri (WebDriverWait) burada toplanır.
 */
public abstract class BasePage {

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    protected WebElement gorunenElement(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void tikla(By locator) {
        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    protected void yaz(By locator, String metin) {
        WebElement element = gorunenElement(locator);
        element.clear();
        element.sendKeys(metin);
    }

    protected String metinAl(By locator) {
        return gorunenElement(locator).getText();
    }

    protected boolean gorunurMu(By locator) {
        try {
            gorunenElement(locator);
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String mevcutUrl() {
        return driver.getCurrentUrl();
    }
}