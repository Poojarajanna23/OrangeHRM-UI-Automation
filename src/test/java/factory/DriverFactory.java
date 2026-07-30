package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import utils.ConfigReader;

import java.time.Duration;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    private DriverFactory() {
        // Prevent object creation.
    }

    public static void createDriver() {

        String browser =
                ConfigReader.get("browser").toLowerCase();

        boolean headless =
                ConfigReader.getBoolean("headless");

        WebDriver webDriver;

        switch (browser) {

            case "chrome":

                WebDriverManager.chromedriver().setup();

                ChromeOptions chromeOptions =
                        new ChromeOptions();

                if (headless) {
                    chromeOptions.addArguments(
                            "--headless=new"
                    );
                }

                chromeOptions.addArguments(
                        "--window-size=1920,1080",
                        "--disable-notifications",
                        "--no-sandbox",
                        "--disable-dev-shm-usage"
                );

                webDriver =
                        new ChromeDriver(chromeOptions);

                break;

            case "firefox":

                WebDriverManager.firefoxdriver().setup();

                FirefoxOptions firefoxOptions =
                        new FirefoxOptions();

                if (headless) {
                    firefoxOptions.addArguments(
                            "-headless"
                    );
                }

                webDriver =
                        new FirefoxDriver(firefoxOptions);

                break;

            default:
                throw new IllegalArgumentException(
                        "Unsupported browser: " + browser
                );
        }

        webDriver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                ConfigReader.getInt(
                                        "page.load.timeout.seconds"
                                )
                        )
                );

        DRIVER.set(webDriver);
    }

    public static WebDriver getDriver() {

        WebDriver webDriver = DRIVER.get();

        if (webDriver == null) {
            throw new IllegalStateException(
                    "WebDriver has not been initialized"
            );
        }

        return webDriver;
    }

    public static void quitDriver() {

        WebDriver webDriver = DRIVER.get();

        if (webDriver != null) {
            webDriver.quit();
            DRIVER.remove();
        }
    }
}