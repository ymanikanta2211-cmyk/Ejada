package com.ejada.config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Singleton ConfigManager.
 * Loads config/config.properties; system properties override file values.
 * Example: mvn test -Dbrowser=firefox -Dheadless=true
 */
public class ConfigManager {

    private static ConfigManager instance;
    private final Properties properties = new Properties();

    private ConfigManager() { loadProperties(); }

    public static synchronized ConfigManager getInstance() {
        if (instance == null) instance = new ConfigManager();
        return instance;
    }

    private void loadProperties() {
        try (InputStream is = getClass().getClassLoader()
                .getResourceAsStream("config/config.properties")) {
            if (is == null) throw new RuntimeException("config/config.properties not found on classpath");
            properties.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load config.properties", e);
        }
    }

    public String  get(String key)        { String s = System.getProperty(key); return s != null ? s : properties.getProperty(key, ""); }
    public boolean getBoolean(String key) { return Boolean.parseBoolean(get(key)); }
    public int     getInt(String key)     { return Integer.parseInt(get(key)); }

    public String  getBrowser()         { return get("browser").toLowerCase(); }
    public boolean isHeadless()         { return getBoolean("headless"); }
    public String  getUiBaseUrl()       { return get("ui.base.url"); }
    public String  getApiBaseUrl()      { return get("api.base.url"); }
    public int     getImplicitWait()    { return getInt("implicit.wait"); }
    public int     getExplicitWait()    { return getInt("explicit.wait"); }
    public int     getPageLoadTimeout() { return getInt("page.load.timeout"); }
    public boolean screenshotOnFail()   { return getBoolean("screenshot.on.failure"); }

    public String getValidUsername()   { return get("sauce.valid.username"); }
    public String getValidPassword()   { return get("sauce.valid.password"); }
    public String getLockedUsername()  { return get("sauce.locked.username"); }
    public String getLockedPassword()  { return get("sauce.locked.password"); }
    public String getInvalidUsername() { return get("sauce.invalid.username"); }
    public String getInvalidPassword() { return get("sauce.invalid.password"); }
}
