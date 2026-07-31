package factory;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.remote.RemoteWebDriver;
import utils.ConfigReader;

import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public final class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    private DriverFactory() {
        // Prevent object creation.
    }

    public static void initializeDriver(
            String scenarioName
    ) {
        if (isDriverInitialized()) {
            throw new IllegalStateException(
                    "WebDriver is already initialized "
                            + "for the current thread."
            );
        }

        WebDriver driver;

        if (ConfigReader.isLocalExecution()) {
            driver = createLocalDriver();

        } else if (ConfigReader.isSauceExecution()) {
            validateSauceConfiguration();
            driver = createSauceDriver(scenarioName);

        } else {
            throw new IllegalArgumentException(
                    "Unsupported execution environment: "
                            + ConfigReader
                            .getExecutionEnvironment()
                            + ". Supported values are "
                            + "'local' and 'sauce'."
            );
        }

        DRIVER.set(driver);

        configureTimeouts();
        configureWindow();
    }

    private static WebDriver createLocalDriver() {
        String browser = normalizeBrowserName();

        return switch (browser) {
            case "chrome" ->
                    createLocalChromeDriver();

            case "firefox" ->
                    createLocalFirefoxDriver();

            case "edge" ->
                    createLocalEdgeDriver();

            default ->
                    throw new IllegalArgumentException(
                            "Unsupported local browser: "
                                    + browser
                    );
        };
    }

    private static WebDriver createLocalChromeDriver() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options =
                new ChromeOptions();

        options.addArguments(
                "--disable-notifications",
                "--disable-popup-blocking"
        );

        if (ConfigReader.isHeadless()) {
            options.addArguments(
                    "--headless=new",
                    "--window-size=1920,1080"
            );
        }

        return new ChromeDriver(options);
    }

    private static WebDriver createLocalFirefoxDriver() {
        WebDriverManager.firefoxdriver().setup();

        FirefoxOptions options =
                new FirefoxOptions();

        if (ConfigReader.isHeadless()) {
            options.addArguments(
                    "-headless",
                    "--width=1920",
                    "--height=1080"
            );
        }

        return new FirefoxDriver(options);
    }

    private static WebDriver createLocalEdgeDriver() {
        WebDriverManager.edgedriver().setup();

        EdgeOptions options =
                new EdgeOptions();

        options.addArguments(
                "--disable-notifications",
                "--disable-popup-blocking"
        );

        if (ConfigReader.isHeadless()) {
            options.addArguments(
                    "--headless=new",
                    "--window-size=1920,1080"
            );
        }

        return new EdgeDriver(options);
    }

    private static WebDriver createSauceDriver(
            String scenarioName
    ) {
        String browser = normalizeBrowserName();

        return switch (browser) {
            case "chrome" -> {
                ChromeOptions options =
                        new ChromeOptions();

                configureSauceCapabilities(
                        options,
                        scenarioName
                );

                yield createRemoteDriver(options);
            }

            case "firefox" -> {
                FirefoxOptions options =
                        new FirefoxOptions();

                configureSauceCapabilities(
                        options,
                        scenarioName
                );

                yield createRemoteDriver(options);
            }

            case "edge" -> {
                EdgeOptions options =
                        new EdgeOptions();

                configureSauceCapabilities(
                        options,
                        scenarioName
                );

                yield createRemoteDriver(options);
            }

            default ->
                    throw new IllegalArgumentException(
                            "Unsupported Sauce Labs browser: "
                                    + browser
                    );
        };
    }

    private static void configureSauceCapabilities(
            MutableCapabilities browserOptions,
            String scenarioName
    ) {
        browserOptions.setCapability(
                "browserVersion",
                ConfigReader.getBrowserVersion()
        );

        browserOptions.setCapability(
                "platformName",
                ConfigReader.getPlatformName()
        );

        Map<String, Object> sauceOptions =
                new HashMap<>();

        sauceOptions.put(
                "username",
                ConfigReader.getSauceUsername()
        );

        sauceOptions.put(
                "accessKey",
                ConfigReader.getSauceAccessKey()
        );

        sauceOptions.put(
                "build",
                ConfigReader.getBuildName()
        );

        sauceOptions.put(
                "name",
                createSauceJobName(scenarioName)
        );

        sauceOptions.put(
                "screenResolution",
                "1920x1080"
        );

        sauceOptions.put(
                "tags",
                new String[]{
                        "OrangeHRM",
                        "Selenium",
                        "Cucumber",
                        ConfigReader.getEnvironment()
                }
        );

        browserOptions.setCapability(
                "sauce:options",
                sauceOptions
        );
    }

    private static String createSauceJobName(
            String scenarioName
    ) {
        if (scenarioName == null
                || scenarioName.isBlank()) {

            return ConfigReader.getJobName();
        }

        return ConfigReader.getJobName()
                + " - "
                + scenarioName;
    }

    private static WebDriver createRemoteDriver(
            MutableCapabilities browserOptions
    ) {
        try {
            URL sauceUrl =
                    new URL(
                            ConfigReader.getSauceUrl()
                    );

            return new RemoteWebDriver(
                    sauceUrl,
                    browserOptions
            );

        } catch (MalformedURLException exception) {
            throw new IllegalStateException(
                    "Invalid Sauce Labs URL: "
                            + ConfigReader.getSauceUrl(),
                    exception
            );
        }
    }

    private static void validateSauceConfiguration() {
        if (ConfigReader
                .getSauceUsername()
                .isBlank()) {

            throw new IllegalStateException(
                    "SAUCE_USERNAME is missing."
            );
        }

        if (ConfigReader
                .getSauceAccessKey()
                .isBlank()) {

            throw new IllegalStateException(
                    "SAUCE_ACCESS_KEY is missing."
            );
        }
    }

    private static void configureTimeouts() {
        WebDriver driver = getDriver();

        driver.manage()
                .timeouts()
                .implicitlyWait(Duration.ZERO);

        driver.manage()
                .timeouts()
                .pageLoadTimeout(
                        Duration.ofSeconds(
                                ConfigReader
                                        .getPageLoadTimeoutSeconds()
                        )
                );

        driver.manage()
                .timeouts()
                .scriptTimeout(
                        Duration.ofSeconds(
                                ConfigReader
                                        .getScriptTimeoutSeconds()
                        )
                );
    }

    private static void configureWindow() {
        if (ConfigReader.isHeadless()) {
            return;
        }

        try {
            getDriver()
                    .manage()
                    .window()
                    .maximize();

        } catch (RuntimeException exception) {
            System.out.println(
                    "Browser window could not be maximized: "
                            + exception.getMessage()
            );
        }
    }

    private static String normalizeBrowserName() {
        String browser = ConfigReader.getBrowser();

        if (browser == null || browser.isBlank()) {
            throw new IllegalStateException(
                    "Browser configuration is missing."
            );
        }

        return browser
                .trim()
                .toLowerCase(Locale.ROOT);
    }

    public static WebDriver getDriver() {
        WebDriver driver = DRIVER.get();

        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver has not been initialized "
                            + "for the current thread."
            );
        }

        return driver;
    }

    public static boolean isDriverInitialized() {
        return DRIVER.get() != null;
    }

    public static void quitDriver() {
        WebDriver driver = DRIVER.get();

        if (driver == null) {
            return;
        }

        try {
            driver.quit();
        } finally {
            DRIVER.remove();
        }
    }
}