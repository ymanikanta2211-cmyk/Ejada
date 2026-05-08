package com.ejada.utils;

import com.ejada.config.ConfigManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

/** Centralised explicit-wait helpers — keeps page objects clean. */
public class WaitUtils {

    private static final int WAIT = ConfigManager.getInstance().getExplicitWait();
    private WaitUtils() {}

    private static WebDriverWait wait(WebDriver d) {
        return new WebDriverWait(d, Duration.ofSeconds(WAIT));
    }

    public static WebElement waitForVisible(WebDriver d, WebElement e)  { return wait(d).until(ExpectedConditions.visibilityOf(e)); }
    public static WebElement waitForClickable(WebDriver d, WebElement e){ return wait(d).until(ExpectedConditions.elementToBeClickable(e)); }
    public static WebElement waitForVisible(WebDriver d, By by)         { return wait(d).until(ExpectedConditions.visibilityOfElementLocated(by)); }
    public static boolean    waitForUrl(WebDriver d, String fragment)   { return wait(d).until(ExpectedConditions.urlContains(fragment)); }
}
