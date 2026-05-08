package com.ejada.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * TestNG runner for Chrome — used by testng.xml to launch scenarios in parallel.
 */
@CucumberOptions(
    features  = "src/test/resources/features",
    glue      = {"com.ejada.hooks", "com.ejada.stepdefs"},
    plugin    = {
        "pretty",
        "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm",
        "html:target/cucumber-reports/chrome-report.html",
        "json:target/cucumber-reports/chrome-cucumber.json"
    },
    tags      = "@ui"
)
public class ChromeRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
