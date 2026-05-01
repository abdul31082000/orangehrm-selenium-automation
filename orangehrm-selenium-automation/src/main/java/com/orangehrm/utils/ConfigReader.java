package com.orangehrm.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * ConfigReader - Reads all configuration from config.properties
 * Centralises environment config so tests don't have hardcoded values.
 */
public class ConfigReader {

    private static Properties properties;
    private static final String CONFIG_PATH = "src/test/resources/config.properties";

    static {
        try {
            FileInputStream fis = new FileInputStream(CONFIG_PATH);
            properties = new Properties();
            properties.load(fis);
            fis.close();
        } catch (IOException e) {
            throw new RuntimeException("config.properties not found at: " + CONFIG_PATH, e);
        }
    }

    public static String getBaseUrl()         { return properties.getProperty("base.url"); }
    public static String getBrowser()         { return properties.getProperty("browser"); }
    public static int getImplicitWait()       { return Integer.parseInt(properties.getProperty("implicit.wait")); }
    public static int getExplicitWait()       { return Integer.parseInt(properties.getProperty("explicit.wait")); }
    public static String getAdminUsername()   { return properties.getProperty("admin.username"); }
    public static String getAdminPassword()   { return properties.getProperty("admin.password"); }
    public static String getNewEmpFirstName() { return properties.getProperty("new.employee.firstname"); }
    public static String getNewEmpLastName()  { return properties.getProperty("new.employee.lastname"); }
    public static String getReportPath()      { return properties.getProperty("report.path"); }
    public static String getScreenshotPath()  { return properties.getProperty("screenshot.path"); }
}
