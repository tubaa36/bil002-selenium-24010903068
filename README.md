# BIL 002 Dönem Projesi - Kısım 2: Selenium + Cucumber

Sakarya Uygulamalı Bilimler Üniversitesi, BIL 002 Yazılım Doğrulama ve Sınama dersi.

Öğrenci: Pamuk Tuba Çelik - 24010903068

## Test edilen uygulama

**https://www.saucedemo.com** (herkese açık, otomasyon için tasarlanmış demo mağaza sitesi).

Neden seçildi: Giriş, ürün listeleme ve sepet akışları içerir, site kararlıdır, demo hesapları sitenin kendisi tarafından verilir (`standard_user` / `secret_sauce`). Gerçek kullanıcı verisi kullanılmaz.

## Test edilen akışlar

- **Giriş:** geçerli giriş, kilitli kullanıcı, yanlış şifre, boş kullanıcı adı (Scenario Outline)
- **Sepet:** ürün ekleme, sepet sayfasında listeleme, birden fazla ürün ekleme (Scenario Outline), boş sepet

## Teknolojiler

Java 17, Maven, Selenium WebDriver 4, Cucumber-JVM 7 (JUnit Platform Engine), JUnit 5, Chrome.

## Proje yapısı

```
src/test/
├── java/tr/edu/sakarya/bil002/selenium/
│   ├── pages/      Page Object sınıfları (BasePage, LoginPage, InventoryPage, CartPage)
│   ├── stepdefs/   Adım tanımları, Hooks, DriverYoneticisi
│   └── runner/     CucumberTestRunner
└── resources/features/   giris.feature, sepet.feature
```

## Çalıştırma

Gereksinimler: Java 17, Maven, Google Chrome.

```
mvn test
```

Ekransız (headless) çalıştırmak için:

```
mvn test -Dheadless=true
```

Sürücü (chromedriver) Selenium Manager tarafından otomatik indirilir. Cucumber HTML raporu `target/cucumber.html` dosyasına yazılır. Başarısız senaryoların ekran görüntüleri `target/screenshots/` altına kaydedilir.