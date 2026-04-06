package config;

import driver.BrowserType;

public class ConfigManager {

    private ConfigManager() {
    }

    public static BrowserType getBrowser() {
        String browser = ConfigReader.get(ConfigKeys.BROWSER.getKey());
        return BrowserType.valueOf(browser.toUpperCase());
    }

    public static String getBaseUrl() {
        return ConfigReader.get(ConfigKeys.BASE_URL.getKey());
    }

    public static int getExplicitWaitSeconds() {
        return Integer.parseInt(ConfigReader.get(ConfigKeys.EXPLICIT_WAIT.getKey()));
    }

    public static int getPollIntervalSeconds() {
        return Integer.parseInt(ConfigReader.get(ConfigKeys.POLL_INTERVAL.getKey()));
    }
}
