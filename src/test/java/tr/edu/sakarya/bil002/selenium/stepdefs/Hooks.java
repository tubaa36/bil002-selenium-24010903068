package tr.edu.sakarya.bil002.selenium.stepdefs;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Her senaryodan önce tarayıcıyı açar, sonra kapatır. Başarısız senaryoda ekran görüntüsü alır.
 */
public class Hooks {

    @Before
    public void tarayiciyiBaslat() {
        DriverYoneticisi.baslat();
    }

    @After
    public void tarayiciyiKapat(Scenario senaryo) {
        if (senaryo.isFailed()) {
            ekranGoruntusuAl(senaryo);
        }
        DriverYoneticisi.kapat();
    }

    private void ekranGoruntusuAl(Scenario senaryo) {
        try {
            byte[] png = ((TakesScreenshot) DriverYoneticisi.driver()).getScreenshotAs(OutputType.BYTES);
            Path klasor = Paths.get("target", "screenshots");
            Files.createDirectories(klasor);
            String dosyaAdi = senaryo.getName().replaceAll("[^a-zA-Z0-9]", "_") + ".png";
            Files.write(klasor.resolve(dosyaAdi), png);
            senaryo.attach(png, "image/png", dosyaAdi);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}