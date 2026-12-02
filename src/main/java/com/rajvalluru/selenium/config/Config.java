package com.rajvalluru.selenium.config;

import java.time.Duration;

/** Central run configuration. Values come from -D system properties, then environment variables, then defaults. */
public final class Config {

    private Config() {}

    public static String get(String key, String defaultValue) {
        String value = System.getProperty(key);
        if (value == null || value.isBlank()) {
            value = System.getenv(key.toUpperCase());
        }
        return (value == null || value.isBlank()) ? defaultValue : value;
    }

    public static String browser() {
        return get("browser", "chrome").toLowerCase();
    }

    public static boolean headless() {
        return Boolean.parseBoolean(get("headless", "false"));
    }

    public static String baseUrl() {
        return get("baseUrl", "https://www.saucedemo.com");
    }

    /** Empty means run against a local browser; otherwise a Selenium Grid / remote endpoint URL. */
    public static String gridUrl() {
        return get("gridUrl", "");
    }

    public static Duration timeout() {
        return Duration.ofSeconds(Long.parseLong(get("timeoutSeconds", "10")));
    }
}
