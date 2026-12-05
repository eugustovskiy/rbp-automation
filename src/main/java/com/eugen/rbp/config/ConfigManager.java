package com.eugen.rbp.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class ConfigManager {
    private static final Properties properties = new Properties();

    static {
        try (InputStream input = ConfigManager.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (input == null) {
                throw new RuntimeException("Unable to find config.properties");
            }
            properties.load(input);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public static String getProperty(String key) {
        String fromCommand = System.getProperty(key);
        if (fromCommand != null) {
            return fromCommand;
        }
        return properties.getProperty(key);
    }

    public static String getBookingUrl() {
        return getProperty("booking.url");
    }

    public static String getAuthUrl() {
        return getProperty("auth.url");
    }

    public static String getBrowserName() {
        return getProperty("browser.name");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(getProperty("browser.headless"));
    }

    public static int getUiWaitSeconds() {
        return Integer.parseInt(getProperty("ui.wait.seconds"));
    }
}
