package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties CONFIG_PROPERTIES =
            new Properties();

    private static final Properties ENVIRONMENT_PROPERTIES =
            new Properties();

    private static final String ENVIRONMENT;

    static {
        try {
            loadConfigProperties();

            ENVIRONMENT = getEnvironmentVariable(
                    "TEST_ENV",
                    CONFIG_PROPERTIES.getProperty(
                            "environment",
                            "qa"
                    )
            ).trim();

            loadEnvironmentProperties(ENVIRONMENT);

        } catch (IOException exception) {
            throw new ExceptionInInitializerError(
                    "Unable to load configuration files: "
                            + exception.getMessage()
            );
        }
    }

    private ConfigReader() {
        // Utility class: prevent object creation.
    }

    private static void loadConfigProperties()
            throws IOException {

        String configFile =
                "config/config.properties";

        try (InputStream configStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream(configFile)) {

            if (configStream == null) {
                throw new IllegalStateException(
                        configFile + " was not found."
                );
            }

            CONFIG_PROPERTIES.load(configStream);
        }
    }

    private static void loadEnvironmentProperties(
            String environment
    ) throws IOException {

        String environmentFile =
                "config/" + environment + ".properties";

        try (InputStream environmentStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream(
                                     environmentFile
                             )) {

            if (environmentStream == null) {
                throw new IllegalStateException(
                        environmentFile
                                + " was not found."
                );
            }

            ENVIRONMENT_PROPERTIES.load(
                    environmentStream
            );
        }
    }

    private static String getEnvironmentVariable(
            String variable,
            String defaultValue
    ) {
        String value = System.getenv(variable);

        if (value == null || value.isBlank()) {
            return defaultValue;
        }

        return value;
    }

    private static String getRequiredValue(
            String value,
            String propertyName
    ) {
        if (value == null || value.isBlank()) {
            throw new IllegalStateException(
                    "Missing required configuration: "
                            + propertyName
            );
        }

        return value.trim();
    }

    public static String getEnvironment() {
        return ENVIRONMENT;
    }

    public static String getExecutionEnvironment() {
        return getEnvironmentVariable(
                "EXECUTION_ENV",
                CONFIG_PROPERTIES.getProperty(
                        "execution.env",
                        "local"
                )
        ).trim();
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
                CONFIG_PROPERTIES.getProperty(
                        "browser",
                        "chrome"
                )
        ).trim();
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(
                getEnvironmentVariable(
                        "HEADLESS",
                        CONFIG_PROPERTIES.getProperty(
                                "headless",
                                "false"
                        )
                )
        );
    }

    public static String getBaseUrl() {
        return getRequiredValue(
                getEnvironmentVariable(
                        "BASE_URL",
                        ENVIRONMENT_PROPERTIES.getProperty(
                                "base.url"
                        )
                ),
                "base.url"
        );
    }

    public static String getPlatformName() {
        return getEnvironmentVariable(
                "PLATFORM_NAME",
                CONFIG_PROPERTIES.getProperty(
                        "platform.name",
                        "Windows 11"
                )
        ).trim();
    }

    public static String getBrowserVersion() {
        return getEnvironmentVariable(
                "BROWSER_VERSION",
                CONFIG_PROPERTIES.getProperty(
                        "browser.version",
                        "latest"
                )
        ).trim();
    }

    public static String getSauceUrl() {
        return getRequiredValue(
                getEnvironmentVariable(
                        "SAUCE_URL",
                        CONFIG_PROPERTIES.getProperty(
                                "sauce.url"
                        )
                ),
                "sauce.url"
        );
    }

    public static String getSauceUsername() {
        return getEnvironmentVariable(
                "SAUCE_USERNAME",
                ""
        ).trim();
    }

    public static String getSauceAccessKey() {
        return getEnvironmentVariable(
                "SAUCE_ACCESS_KEY",
                ""
        ).trim();
    }

    public static String getBuildName() {
        return getEnvironmentVariable(
                "BUILD_NAME",
                "OrangeHRM Build"
        ).trim();
    }

    public static String getJobName() {
        return getEnvironmentVariable(
                "JOB_NAME",
                "OrangeHRM Tests"
        ).trim();
    }

    public static String getOrangeHrmUsername() {
        return getEnvironmentVariable(
                "ORANGEHRM_USERNAME",
                "Admin"
        ).trim();
    }

    public static String getOrangeHrmPassword() {
        return getEnvironmentVariable(
                "ORANGEHRM_PASSWORD",
                "admin123"
        ).trim();
    }

    public static int getExplicitWaitSeconds() {
        return getIntegerProperty(
                "explicit.wait.seconds",
                "15"
        );
    }

    public static int getPageLoadTimeoutSeconds() {
        return getIntegerProperty(
                "page.load.timeout.seconds",
                "30"
        );
    }

    public static int getScriptTimeoutSeconds() {
        return getIntegerProperty(
                "script.timeout.seconds",
                "30"
        );
    }

    private static int getIntegerProperty(
            String propertyName,
            String defaultValue
    ) {
        String configuredValue =
                CONFIG_PROPERTIES.getProperty(
                        propertyName,
                        defaultValue
                );

        try {
            return Integer.parseInt(
                    configuredValue.trim()
            );
        } catch (NumberFormatException exception) {
            throw new IllegalStateException(
                    "Configuration property '"
                            + propertyName
                            + "' must be a valid integer. "
                            + "Current value: "
                            + configuredValue,
                    exception
            );
        }
    }
}