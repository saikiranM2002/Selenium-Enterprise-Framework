package com.swaglabs.config;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {
    private Properties prop;

    public ConfigReader() {
        String filepath = System.getProperty("user.dir") + "/src/main/resources/config.properties";
        try (FileInputStream fis = new FileInputStream(filepath)) {
            prop = new Properties();
            prop.load(fis);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties file.", e);
        }
    }

    private String getRequiredProperty(String key) {
        String value = prop.getProperty(key);
        if (value != null && !value.isBlank()) {
            return value.trim();
        } else {
            throw new IllegalArgumentException("No Property Key/Value Found in config! for key= " + key);
        }

    }

    public String getUrl() {
        return getRequiredProperty("url");
    }

    public String getBrowser() {
        return getRequiredProperty("browser");
    }

    public int getExplicitWait() {
        int value = Integer.parseInt(getRequiredProperty("explicitWait"));
        if (value > 0) {
            return value;
        } else {
            throw new IllegalArgumentException("Invalid Value : " + value + " for Explicit Wait");
        }
    }

}
