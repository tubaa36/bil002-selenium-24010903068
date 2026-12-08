Feature: Ödeme
  Kullanıcı sepetindeki ürünler için bilgilerini girip siparişi tamamlayabilmeli,
  eksik bilgiyle ödeme yapamamalı

  Scenario: Sipariş başarıyla tamamlanır
    Given giriş yapmış bir kullanıcıyım
    When "Sauce Labs Backpack" ürününü sepete eklerse
    And sepet sayfasına giderse
    And ödeme adımına geçerse
    And "Tuba" adı, "Celik" soyadı ve "54000" posta koduyla bilgilerini girip devam ederse
    And siparişi tamamlarsa
    Then siparişin tamamlandığını görmeliyim

  Scenario Outline: Eksik bilgiyle ödeme reddedilir
    Given giriş yapmış bir kullanıcıyım
    When "Sauce Labs Backpack" ürününü sepete eklerse
    And sepet sayfasına giderse
    And ödeme adımına geçerse
    And "<ad>" adı, "<soyad>" soyadı ve "<postaKodu>" posta koduyla bilgilerini girip devam ederse
    Then ödeme formunda "<uyari>" uyarısını görmeliyim

    Examples:
      | ad   | soyad | postaKodu | uyari                    |
      |      | Celik | 54000     | First Name is required   |
      | Tuba |       | 54000     | Last Name is required    |
      | Tuba | Celik |           | Postal Code is required  |