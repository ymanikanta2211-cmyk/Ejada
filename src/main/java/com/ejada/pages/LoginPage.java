package com.ejada.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** Page Object for https://www.saucedemo.com/ login page. */
public class LoginPage extends BasePage {

    @FindBy(id = "user-name")              private WebElement usernameField;
    @FindBy(id = "password")               private WebElement passwordField;
    @FindBy(id = "login-button")           private WebElement loginButton;
    @FindBy(css = "[data-test='error']") private WebElement errorMessage;

    public LoginPage(WebDriver driver) { super(driver); }

    public void open(String url)                        { driver.get(url); }
    public void enterUsername(String u)                 { type(usernameField, u); }
    public void enterPassword(String p)                 { type(passwordField, p); }
    public void clickLogin()                            { click(loginButton); }
    public void login(String u, String p)               { enterUsername(u); enterPassword(p); clickLogin(); }
    public boolean isErrorDisplayed()                  { return isDisplayed(errorMessage); }
    public String  getErrorMessage()                   { return getText(errorMessage); }
}
