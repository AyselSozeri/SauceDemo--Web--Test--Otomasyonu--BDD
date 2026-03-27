package hooks;

import BaseFiles.ConfigReader;
import BaseFiles.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import io.cucumber.java.AfterStep;


public class Hooks {

    @Before
    public void beforeScenario() {
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        DriverFactory.initDriver(headless, ConfigReader.implicitSec());
    }

    @After
    public void afterScenario(Scenario scenario) {
        try {
            if (scenario.isFailed()) {
                byte[] png = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "failure-screenshot");
            }
        } catch (Exception ignored) {}

        // -DkeepOpen=true dersen tarayıcı kapanmaz (debug için)
        boolean keepOpen = Boolean.parseBoolean(System.getProperty("keepOpen", "false"));
        if (keepOpen) return;

        // -DendWaitSec=5 gibi verirsen test bitince 5sn bekler sonra kapanır
        int endWaitSec = Integer.parseInt(System.getProperty("endWaitSec", "0"));
        if (endWaitSec > 0) {
            try { Thread.sleep(endWaitSec * 1000L); } catch (InterruptedException ignored) {}
        }

        DriverFactory.quitDriver();
    }


    @AfterStep
    public void afterStep(Scenario scenario) {
        try {
            Thread.sleep(5000); // her adım 5 saniye bekler
        } catch (InterruptedException ignored) {}
    }
}