package com.ejada.pages;

import com.ejada.utils.WaitUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;

/** Base class for all Page Objects. */
public abstract class BasePage {

    protected final WebDriver driver;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    protected void   click(WebElement e)              { WaitUtils.waitForClickable(driver, e).click(); }
    protected void   type(WebElement e, String text)  { WaitUtils.waitForVisible(driver, e).clear(); e.sendKeys(text); }
    protected String getText(WebElement e)            { return WaitUtils.waitForVisible(driver, e).getText(); }
    protected boolean isDisplayed(WebElement e)       { try { return e.isDisplayed(); } catch (Exception ex) { return false; } }
}
