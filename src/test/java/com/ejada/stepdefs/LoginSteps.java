package com.ejada.stepdefs;

import com.ejada.config.ConfigManager;
import com.ejada.pages.InventoryPage;
import com.ejada.pages.LoginPage;
import com.ejada.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginSteps {

    private LoginPage    loginPage;
    private InventoryPage inventoryPage;

    @Given("I am on the SauceDemo login page")
    public void iAmOnLoginPage() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.open(ConfigManager.getInstance().getUiBaseUrl());
    }

    @When("I login with username {string} and password {string}")
    public void iLogin(String username, String password) {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.login(username, password);
    }

    @Then("I should be redirected to the inventory page")
    public void iShouldBeOnInventoryPage() {
        inventoryPage = new InventoryPage(DriverFactory.getDriver());
        assertThat(inventoryPage.isOnInventoryPage())
                .as("Should be on inventory page").isTrue();
    }

    @And("the page title should be {string}")
    public void thePageTitleShouldBe(String expected) {
        inventoryPage = new InventoryPage(DriverFactory.getDriver());
        assertThat(inventoryPage.getPageTitle()).as("Page title").isEqualTo(expected);
    }

    @Then("I should see the error message {string}")
    public void iShouldSeeErrorMessage(String expected) {
        loginPage = new LoginPage(DriverFactory.getDriver());
        assertThat(loginPage.isErrorDisplayed()).as("Error should be visible").isTrue();
        assertThat(loginPage.getErrorMessage()).as("Error text").isEqualTo(expected);
    }
}
