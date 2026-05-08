package com.ejada.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/** Captures a screenshot and attaches it to the Allure report. */
public class ScreenshotUtils {

    private static final Logger log = LoggerFactory.getLogger(ScreenshotUtils.class);
    private static final String DIR = "target/screenshots/";

    private ScreenshotUtils() {}

    public static void captureAndAttach(WebDriver driver, String name) {
        if (driver == null) return;
        try {
            byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            String ts    = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String safe  = name.replaceAll("[^a-zA-Z0-9_\\-]", "_");
            Path dir     = Paths.get(DIR);
            Files.createDirectories(dir);
            Files.write(dir.resolve(safe + "_" + ts + ".png"), bytes);
            Allure.addAttachment("Failure: " + name, "image/png", new ByteArrayInputStream(bytes), ".png");
        } catch (IOException e) {
            log.error("Screenshot failed", e);
        }
    }
}
