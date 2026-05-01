package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads values from config.properties file
 * Avoids hardcoding test data in test classes
 */
public class ConfigReader {

    private static Properties properties = new Properties();

    // Load properties file once when class is first used
    static {
        try {
            FileInputStream file = new FileInputStream(
                "src/test/resources/config.properties"
            );
            properties.load(file);
            file.close();
        } catch (IOException e) {
            throw new RuntimeException("config.properties file not found! " + e.getMessage());
        }
    }

    public static String getBaseUrl() {
        return properties.getProperty("base.url");
    }

    public static String getValidUsername() {
        return properties.getProperty("valid.username");
    }

    public static String getValidPassword() {
        return properties.getProperty("valid.password");
    }

    public static String getBrowser() {
        return properties.getProperty("browser");
    }

    public static int getImplicitWait() {
        return Integer.parseInt(properties.getProperty("implicit.wait"));
    }

    public static int getExplicitWait() {
        return Integer.parseInt(properties.getProperty("explicit.wait"));
    }

    public static String getReportsPath() {
        return properties.getProperty("reports.path");
    }

    public static String getScreenshotsPath() {
        return properties.getProperty("screenshots.path");
    }
}
