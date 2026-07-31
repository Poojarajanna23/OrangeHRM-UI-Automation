package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties CONFIG_PROPERTIES = new Properties();
    private static final Properties ENVIRONMENT_PROPERTIES = new Properties();

    static {
        loadMainConfiguration();
        loadEnvironmentConfiguration();
    }

    private ConfigReader() {
        // Prevent object creation.
    }

    private static void loadMainConfiguration() {
        loadPropertiesFile(
                "config/config.properties",
                CONFIG_PROPERTIES
        );
    }

    private static void loadEnvironmentConfiguration() {
        String environment = getEnvironmentVariable(
                "TEST_ENV",
                getConfigProperty("environment", "qa")
        );

        String environmentFile =
                "config/" + environment.toLowerCase() + ".properties";

        loadPropertiesFile(
                environmentFile,
                ENVIRONMENT_PROPERTIES
        );
    }

    private static void loadPropertiesFile(
            String resourcePath,
            Properties targetProperties
    ) {
        try (InputStream inputStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Configuration file was not found: "
                                + resourcePath
                );
            }

            targetProperties.load(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Unable to load configuration file: "
                            + resourcePath,
                    exception
            );
        }
    }

    public static String getEnvironment() {
        return getEnvironmentVariable(
                "TEST_ENV",
                getConfigProperty("environment", "qa")
        );
    }

    public static String getBaseUrl() {
        return getRequiredEnvironmentProperty("base.url");
    }

    public static String getExecutionEnvironment() {
        return getEnvironmentVariable(
                "EXECUTION_ENV",
                getConfigProperty("execution.env", "local")
        );
    }

    public static boolean isLocalExecution() {
        return "local".equalsIgnoreCase(
                getExecutionEnvironment()
        );
    }

    public static boolean isSauceExecution() {
        return "sauce".equalsIgnoreCase(
                getExecutionEnvironment()
        );
    }

    public static String getBrowser() {
        return getEnvironmentVariable(
                "BROWSER",
                getConfigProperty("browser", "chrome")
        );
    }

    public static boolean isHeadless() {
        String value = getEnvironmentVariable(
                "HEADLESS",
                getConfigProperty("headless", "false")
        );

        return Boolean.parseBoolean(value);
    }

    public static String getBrowserVersion() {
        return getEnvironmentVariable(
                "BROWSER_VERSION",
                getConfigProperty("browser.version", "latest")
        );
    }

    public static String getPlatformName() {
        return getEnvironmentVariable(
                "PLATFORM_NAME",
                getConfigProperty("platform.name", "Windows 11")
        );
    }

    public static String getSauceUrl() {
        return getEnvironmentVariable(
                "SAUCE_URL",
                getConfigProperty(
                        "sauce.url",
                        "https://ondemand.us-west-1.saucelabs.com:443/wd/hub"
                )
        );
    }

    public static String getSauceUsername() {
        return getRequiredEnvironmentVariable(
                "SAUCE_USERNAME"
        );
    }

    public static String getSauceAccessKey() {
        return getRequiredEnvironmentVariable(
                "SAUCE_ACCESS_KEY"
        );
    }

    public static String getBuildName() {
        return getEnvironmentVariable(
                "BUILD_NAME",
                "OrangeHRM-local-build"
        );
    }

    public static String getJobName() {
        return getEnvironmentVariable(
                "JOB_NAME",
                "OrangeHRM-"
                        + getBrowser()
                        + "-"
                        + getPlatformName()
        );
    }

    public static String getOrangeHrmUsername() {
        return getRequiredEnvironmentVariable(
                "ORANGEHRM_USERNAME"
        );
    }

    public static String getOrangeHrmPassword() {
        return getRequiredEnvironmentVariable(
                "ORANGEHRM_PASSWORD"
        );
    }

    public static long getExplicitWaitSeconds() {
        return getLongValue(
                "EXPLICIT_WAIT_SECONDS",
                "explicit.wait.seconds",
                15
        );
    }

    public static long getPageLoadTimeoutSeconds() {
        return getLongValue(
                "PAGE_LOAD_TIMEOUT_SECONDS",
                "page.load.timeout.seconds",
                30
        );
    }

    public static long getScriptTimeoutSeconds() {
        return getLongValue(
                "SCRIPT_TIMEOUT_SECONDS",
                "script.timeout.seconds",
                30
        );
    }

    private static long getLongValue(
            String environmentVariable,
            String propertyName,
            long defaultValue
    ) {
        String value = getEnvironmentVariable(
                environmentVariable,
                getConfigProperty(
                        propertyName,
                        String.valueOf(defaultValue)
                )
        );

        try {
            return Long.parseLong(value);
        } catch (NumberFormatException exception) {
            throw new IllegalStateException(
                    "Invalid numeric value for "
                            + propertyName
                            + ": "
                            + value,
                    exception
            );
        }
    }

    private static String getConfigProperty(
            String propertyName,
            String defaultValue
    ) {
        String value =
                CONFIG_PROPERTIES.getProperty(propertyName);

        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        return value.trim();
    }

    private static String getRequiredEnvironmentProperty(
            String propertyName
    ) {
        String value =
                ENVIRONMENT_PROPERTIES.getProperty(propertyName);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Required environment property is missing: "
                            + propertyName
            );
        }

        return value.trim();
    }

    private static String getEnvironmentVariable(
            String variableName,
            String defaultValue
    ) {
        String value = System.getenv(variableName);

        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        return value.trim();
    }

    private static String getRequiredEnvironmentVariable(
            String variableName
    ) {
        String value = System.getenv(variableName);

        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Required environment variable is missing: "
                            + variableName
            );
        }

        return value.trim();
    }
}