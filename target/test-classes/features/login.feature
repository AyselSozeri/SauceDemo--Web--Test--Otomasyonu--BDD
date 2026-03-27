Feature: SauceDemo Login

  Scenario: Kullanıcı geçerli bilgilerle giriş yapar
    Given SauceDemo gidilir
    And "common@UserName" tiklanir
    And "common@UserName" alanına "standard_user" yazılır
    And "common@passwordInput" tiklanir
    And "common@passwordInput" alanına "secret_sauce" yazılır
    And "common@loginButton" tiklanir
    And "common@cantaEkleButton" tiklanir
    And "common@sepet" tiklanir
    Then "common@sepetBadge1" gorunur
    Then sepet "dolu" olmali
    And "common@devamAlisveris" tiklanir
    And filtre "Price (low to high)" secilir
    And "common@sekme" tiklanir
    And sayfa en alta scroll edilir
    And "common@about" tiklanir








    #And "trendyoLogin@loginSubmitButton" tiklanir
    #And "common@searchBoxDiv" tiklanir
    #And "common@searchBox" alanına "Penti Çanta" yazılır
    #And "common@ÇantaÜrünKartı" tiklanir
    #And "common@canta_pictures" tiklanir
    #And yeni açılan sekmeye geçilir
    #And "common@PopupAnladim" tiklanir
    #And "common@SepeteEkle" tiklanir
    #And sepete gidilir
    #And "common@Sepetegit" tiklanir
    #And cantanın sepette oldugunu dogrula
    #And "common@DeleteButton" tiklanir
    #And Sepetin bos oldugunu dogrula
    #And "common@SepetBosMesaji" elementi artık görünmemelidir
    #And sepetteki ürün silinir ve silindiği doğrulanır


















