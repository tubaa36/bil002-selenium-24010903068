Feature: Giriş ekranı
  Kullanıcı geçerli bilgilerle giriş yapabilmeli, geçersiz bilgilerde hata görmeli

  Scenario: Geçerli kullanıcı giriş yapar
    Given giriş sayfasındayım
    When "standard_user" kullanıcısı "secret_sauce" şifresiyle giriş yaparsa
    Then ürünler sayfasını görmeliyim

  Scenario Outline: Geçersiz bilgiler reddedilir
    Given giriş sayfasındayım
    When "<kullanici>" kullanıcısı "<sifre>" şifresiyle giriş yaparsa
    Then "<mesaj>" hata mesajını görmeliyim

    Examples:
      | kullanici       | sifre        | mesaj                                |
      | locked_out_user | secret_sauce | Sorry, this user has been locked out |
      | standard_user   | yanlis       | Username and password do not match   |
      |                 | secret_sauce | Username is required                 |