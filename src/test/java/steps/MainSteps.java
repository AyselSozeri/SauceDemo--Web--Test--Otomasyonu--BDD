package steps;

import BaseFiles.ConfigReader;
import BaseFiles.DriverFactory;
import GeneralFiles.BasePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.support.ui.ExpectedConditions;



public class MainSteps extends BasePage {

    private final By username = By.id("user-name");
    private final By password = By.id("password");
    private final By loginBtn = By.id("login-button");

    @Given("SauceDemo gidilir")
    public void sauceDemoGidilir() {
        DriverFactory.getDriver().get(ConfigReader.baseUrl());
    }

    @And("{string} tiklanir")
    public void tiklanir(String key) {
        click(locatorGetir(key));
    }

    @And("{string} alanına {string} yazılır")
    public void alanaYazilir(String key, String text) {
        type(locatorGetir(key), text);
    }

    @Then("{string} gorunur")
    public void gorunur(String key) {
        By locator = locatorGetir(key);
        if (!isVisible(locator)) {
            throw new RuntimeException("Element görünmedi: " + key);
        }
    }

    @Then("sepet {string} olmali")
    public void sepetDurumu(String durum) {

        boolean dolu = isVisible(By.className("shopping_cart_badge"));

        if (durum.equalsIgnoreCase("dolu") && dolu) {
            System.out.println("🟢 Sepet dolu.");
        }
        else if (durum.equalsIgnoreCase("bos") && !dolu) {
            System.out.println("🔴 Sepet boş.");
        }
        else {
            throw new RuntimeException("Sepet durumu beklenenden farklı!");
        }
    }


    @And("filtre {string} secilir")
    public void filtreSecilir(String visibleText) {

        By dd = locatorGetir("common@filtrele");

        // dropdown görünür olsun
        click(dd);

        // 1) seçimi yap (elementi her zaman taze bul)
        wait.until(ExpectedConditions.presenceOfElementLocated(dd));
        Select select1 = new Select(driver.findElement(dd));
        select1.selectByVisibleText(visibleText);

        // 2) sayfa/DOM yenilenebileceği için: tekrar bulup doğrula (stale-safe)
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(dd));
            Select select2 = new Select(driver.findElement(dd));
            String secili = select2.getFirstSelectedOption().getText();
            System.out.println("✅ Filtre seçildi: " + secili);
        } catch (StaleElementReferenceException e) {
            // yine stale olursa bir kere daha dene
            wait.until(ExpectedConditions.presenceOfElementLocated(dd));
            Select select3 = new Select(driver.findElement(dd));
            String secili2 = select3.getFirstSelectedOption().getText();
            System.out.println("✅ Filtre seçildi (retry): " + secili2);
        }
    }

    @And("sayfa en alta scroll edilir")
    public void sayfaEnAltaScrollEdilir() {
        scrollEnAltaIn();
    }


    private By locatorGetir(String key) {
        return switch (key) {
            case "common@UserName" -> username;
            case "common@passwordInput" -> password;
            case "common@loginButton" -> loginBtn;

            case "common@cantaEkleButton" -> By.id("add-to-cart-sauce-labs-backpack");
            case "common@sepet" -> By.xpath("//a[@data-test='shopping-cart-link']");
            case "common@sepetBadge1" -> By.xpath("//span[@class='shopping_cart_badge' and text()='1']");
            case "common@filtrele" -> By.cssSelector("[data-test='product-sort-container']");
            case "common@devamAlisveris" -> By.id("continue-shopping");
            case "common@sekme" -> By.id("react-burger-menu-btn");
            case "common@about" -> By.xpath("//a[@id='about_sidebar_link']");




            default -> throw new RuntimeException("Locator bulunamadı: " + key);
        };
    }
}