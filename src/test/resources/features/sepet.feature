Feature: Alışveriş sepeti
  Giriş yapmış kullanıcı ürünleri sepete ekleyebilmeli ve sepetinde görebilmeli

  Scenario: Ürün sepete eklenir
    Given giriş yapmış bir kullanıcıyım
    When "Sauce Labs Backpack" ürününü sepete eklerse
    Then sepet simgesinde 1 ürün görmeliyim

  Scenario: Eklenen ürün sepet sayfasında listelenir
    Given giriş yapmış bir kullanıcıyım
    When "Sauce Labs Backpack" ürününü sepete eklerse
    And sepet sayfasına giderse
    Then sepet sayfasında "Sauce Labs Backpack" ürününü görmeliyim

  Scenario Outline: Birden fazla ürün sepete eklenir
    Given giriş yapmış bir kullanıcıyım
    When "<ilkUrun>" ürününü sepete eklerse
    And "<ikinciUrun>" ürününü sepete eklerse
    Then sepet simgesinde 2 ürün görmeliyim

    Examples:
      | ilkUrun               | ikinciUrun              |
      | Sauce Labs Backpack   | Sauce Labs Bike Light   |
      | Sauce Labs Onesie     | Sauce Labs Fleece Jacket |

  Scenario: Ürün eklenmezse sepet boştur
    Given giriş yapmış bir kullanıcıyım
    When sepet sayfasına giderse
    Then sepet boş olmalı