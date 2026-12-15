package com.qa.framework.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {

    private ConfigManager()
    {

    }
    private static final Properties prop = new Properties();
    static {

        // Reads the environment from Maven mvn clean test -Denv=staging defaults to QA when not provided.
        String environment = System.getProperty("env", "qa")
                           .trim()
                           .toLowerCase();
        // Dynamically constructs the configuration resource path 

        String fileName = "config/" + environment + ".properties";

        // Loads the properties file from the classpath.
        try (InputStream file = ConfigManager.class
                .getClassLoader()
                .getResourceAsStream(fileName)) {

            // Stops framework initialization if the configuration file is missing.
            if (file == null) {
                throw new IllegalStateException(
                    "Configuration file not found: " + fileName);
            }

            // Loads key-value pairs into the Properties object.
            prop.load(file);

        } catch (IOException e) {

            // Fails fast if the configuration file cannot be read.
            throw new IllegalStateException(
                "Unable to load configuration: " + fileName, e);
        }
    }
    
    public static String getProperty(String property)
    {
         String value = prop.getProperty(property);

        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(
                "Missing or empty configuration property: " + property);
        }

        return value.trim();
    }

    public static int getIntProperty(String property)
    {
            String value = getProperty(property);

    try {
        return Integer.parseInt(value);

    } catch (NumberFormatException e) {

        throw new IllegalArgumentException(
                "Invalid integer value for property: " + property
                + ". Expected an integer, but found: " + value, e);
    }

    }

    public static boolean getBooleanProperty(String property)
    {
         String value = getProperty(property);

        if (!value.equalsIgnoreCase("true")
                && !value.equalsIgnoreCase("false")) {

            throw new IllegalArgumentException(
                    "Invalid boolean value for property: " + property
                    + ". Expected true or false, but found: " + value);
        }

        return Boolean.parseBoolean(value);
    }

    public static float getFloatProperty(String property)
    {
        String value = getProperty(property);

    try {
        return Float.parseFloat(value);

    } catch (NumberFormatException e) {

        throw new IllegalArgumentException(
                "Invalid float value for property: " + property
                + ". Expected a float, but found: " + value, e);
    }
    }
}
