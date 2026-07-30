package utils;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class ConfigReader {

    private static final Properties DEFAULT_PROPERTIES =
            new Properties();

    private static final Properties ENVIRONMENT_PROPERTIES =
            new Properties();

    static {
        loadProperties(
                DEFAULT_PROPERTIES,
                "config/config.properties"
        );

        String environment = getFirstAvailableValue(
                System.getProperty("environment"),
                System.getenv("TEST_ENV"),
                DEFAULT_PROPERTIES.getProperty("environment")
        );

        loadProperties(
                ENVIRONMENT_PROPERTIES,
                "config/" + environment + ".properties"
        );
    }

    private ConfigReader() {
        // Prevent object creation.
    }

    private static void loadProperties(
            Properties properties,
            String filePath) {

        try (InputStream inputStream =
                     ConfigReader.class
                             .getClassLoader()
                             .getResourceAsStream(filePath)) {

            if (inputStream == null) {
                throw new IllegalStateException(
                        "Configuration file not found: " + filePath
                );
            }

            properties.load(inputStream);

        } catch (IOException exception) {
            throw new IllegalStateException(
                    "Unable to load configuration file: " + filePath,
                    exception
            );
        }
    }

    public static String get(String key) {

        // First priority: Maven or JVM system property.
        String value = System.getProperty(key);

        if (isNotBlank(value)) {
            return value.trim();
        }

        // Second priority: operating-system environment variable.
        String environmentVariableName =
                convertToEnvironmentVariable(key);

        value = System.getenv(environmentVariableName);

        if (isNotBlank(value)) {
            return value.trim();
        }

        // Third priority: environment-specific properties.
        value = ENVIRONMENT_PROPERTIES.getProperty(key);

        if (isNotBlank(value)) {
            return value.trim();
        }

        // Fourth priority: default properties.
        value = DEFAULT_PROPERTIES.getProperty(key);

        if (isNotBlank(value)) {
            return value.trim();
        }

        throw new IllegalStateException(
                "Configuration value not found: " + key
        );
    }

    public static String getRequiredSecret(
            String environmentVariableName) {

        String secret =
                System.getenv(environmentVariableName);

        if (!isNotBlank(secret)) {
            throw new IllegalStateException(
                    "Required secret is missing: "
                            + environmentVariableName
            );
        }

        return secret.trim();
    }

    public static int getInt(String key) {

        try {
            return Integer.parseInt(get(key));

        } catch (NumberFormatException exception) {

            throw new IllegalStateException(
                    "Configuration value must be numeric: " + key,
                    exception
            );
        }
    }

    public static boolean getBoolean(String key) {
        return Boolean.parseBoolean(get(key));
    }

    private static String convertToEnvironmentVariable(
            String key) {

        return key.toUpperCase()
                .replace(".", "_")
                .replace("-", "_");
    }

    private static boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }

    private static String getFirstAvailableValue(
            String... values) {

        for (String value : values) {

            if (isNotBlank(value)) {
                return value.trim();
            }
        }

        throw new IllegalStateException(
                "Execution environment is not configured"
        );
    }
}