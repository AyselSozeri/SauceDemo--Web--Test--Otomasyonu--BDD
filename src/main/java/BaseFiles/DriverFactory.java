package BaseFiles;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
    private static final ThreadLocal<WebDriver> driverTL = new ThreadLocal<>();

    public static WebDriver getDriver() {
        return driverTL.get();
    }

    public static void initDriver(boolean headless, long implicitWaitSec) {
        if (driverTL.get() != null) return;

        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();

        // --- Chrome popupları kapat (Password Manager + Leak Detection) ---
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false);
        prefs.put("profile.default_content_setting_values.notifications", 2);
        options.setExperimentalOption("prefs", prefs);

        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--incognito"); // veya --guest

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        WebDriver driver = new ChromeDriver(options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWaitSec));
        driver.manage().window().maximize();

        driverTL.set(driver);
    }

    public static void quitDriver() {
        WebDriver driver = driverTL.get();
        if (driver != null) {
            driver.quit();
            driverTL.remove();
        }
    }
}