package driver;

public enum BrowserType {

    CHROME,
    FIREFOX,
    EDGE,
    SAFARI;

    public static BrowserType fromString(String browser) {
        return BrowserType.valueOf(browser.toUpperCase());
    }
}
