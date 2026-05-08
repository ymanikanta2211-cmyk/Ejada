package com.ejada.utils;

import com.ejada.config.ConfigManager;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.firefox.FirefoxProfile;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

/**
 * DriverFactory uses ThreadLocal to guarantee thread-safety during
 * parallel TestNG execution.  Each thread owns its own WebDriver instance.
 */
public class DriverFactory {

    private static final ThreadLocal<WebDriver> DRIVER_THREAD = new ThreadLocal<>();
    private static final ConfigManager CONFIG = ConfigManager.getInstance();
    private static final String WINDOW_SIZE = "1920,1080";

    private DriverFactory() {}

    /** Initialises a WebDriver for the current thread using config file value. */
    public static void initDriver() {
        initDriver(CONFIG.getBrowser());
    }

    /** Initialises a WebDriver for the current thread with the given browser. */
    public static void initDriver(String browser) {
        WebDriver driver;
        switch (browser.toLowerCase()) {
            case "firefox":
                WebDriverManager.firefoxdriver().setup();
                FirefoxProfile profile = new FirefoxProfile();

                // Disable save password popup
                profile.setPreference("signon.rememberSignons", false);
                profile.setPreference("signon.autofillForms", false);

                // Disable password breach alerts
                profile.setPreference("signon.management.page.breach-alerts.enabled", false);

                // Disable Firefox Relay popup
                profile.setPreference("signon.firefoxRelay.feature", "disabled");

                // Disable notifications
                profile.setPreference("dom.webnotifications.enabled", false);

                // Disable credential management
                profile.setPreference("identity.fxaccounts.enabled", false);

                FirefoxOptions options = new FirefoxOptions();
                options.setProfile(profile);
                if (CONFIG.isHeadless()) options.addArguments("--headless");
                driver = new FirefoxDriver(options);
                break;
            case "chrome":
            default:
                WebDriverManager.chromedriver().setup();
                ChromeOptions chromeOpts = getChromeOptions();
                driver = new ChromeDriver(chromeOpts);
                break;
        }
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(CONFIG.getImplicitWait()));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(CONFIG.getPageLoadTimeout()));
        driver.manage().window().maximize();
        DRIVER_THREAD.set(driver);
    }

    private static ChromeOptions getChromeOptions() {
        ChromeOptions chromeOpts = new ChromeOptions();
        Map<String, Object> prefs = new HashMap<>();

        // Disable password save popup
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);

        // Disable password breach detection
        prefs.put("profile.password_manager_leak_detection", false);

        // Disable notifications
        prefs.put("profile.default_content_setting_values.notifications", 2);

        chromeOpts.setExperimentalOption("prefs", prefs);

        // Optional browser arguments
        chromeOpts.addArguments("--disable-notifications");
        chromeOpts.addArguments("--incognito");
        if (CONFIG.isHeadless()) {
            chromeOpts.addArguments("--headless=new");
            chromeOpts.addArguments("--disable-gpu");
        }
        chromeOpts.addArguments("--no-sandbox", "--disable-dev-shm-usage", "--window-size=" + WINDOW_SIZE);
        return chromeOpts;
    }

    public static WebDriver getDriver() {
        if (DRIVER_THREAD.get() == null)
            throw new IllegalStateException("WebDriver not initialised. Call initDriver() first.");
        return DRIVER_THREAD.get();
    }

    public static void quitDriver() {
        WebDriver d = DRIVER_THREAD.get();
        if (d != null) { d.quit(); DRIVER_THREAD.remove(); }
    }
}
