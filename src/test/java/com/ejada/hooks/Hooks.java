package com.ejada.hooks;

import com.ejada.config.ConfigManager;
import com.ejada.utils.DriverFactory;
import com.ejada.utils.ScreenshotUtils;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Cucumber lifecycle hooks.
 * The browser can be overridden at runtime: mvn test -Dbrowser=firefox
 */
public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);

    @Before(order = 1)
    public void setUp(Scenario scenario) {
        String browser = System.getProperty("browser", ConfigManager.getInstance().getBrowser());
        log.info(">>> Starting: [{}] on [{}]", scenario.getName(), browser);
        DriverFactory.initDriver(browser);
    }

    @After(order = 1)
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && ConfigManager.getInstance().screenshotOnFail()) {
            log.warn("FAILED: {} - taking screenshot", scenario.getName());
            ScreenshotUtils.captureAndAttach(DriverFactory.getDriver(), scenario.getName());
        }
        log.info("<<< Finished: [{}] Status: {}", scenario.getName(), scenario.getStatus());
        DriverFactory.quitDriver();
    }
}
