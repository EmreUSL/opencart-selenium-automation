package config;

public enum ConfigKeys {
    BROWSER("browser"),
    BASE_URL("base_url"),
    EXPLICIT_WAIT("explicit_wait"),
    POLL_INTERVAL("poll_interval");
    private final String key;
    ConfigKeys(String key) {
        this.key = key;
    }
    public String getKey() {
        return key;
    }
}
