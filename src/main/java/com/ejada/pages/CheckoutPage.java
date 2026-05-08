package com.ejada.pages;

import com.ejada.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** Page Object for Checkout Step One and Step Two. */
public class CheckoutPage extends BasePage {

    @FindBy(id = "first-name")              private WebElement firstNameField;
    @FindBy(id = "last-name")               private WebElement lastNameField;
    @FindBy(id = "postal-code")             private WebElement postalCodeField;
    @FindBy(id = "continue")               private WebElement continueBtn;
    @FindBy(id = "finish")                 private WebElement finishBtn;
    @FindBy(css = ".summary_total_label")  private WebElement orderTotal;

    public CheckoutPage(WebDriver driver) { super(driver); }

    public boolean isOnCheckoutStepOne() {
        WaitUtils.waitForVisible(driver, By.id("checkout_info_container"));
        return driver.getCurrentUrl().contains("checkout-step-one");
    }

    public void fillShippingInfo(String fn, String ln, String zip) {
        type(firstNameField, fn); type(lastNameField, ln); type(postalCodeField, zip);
    }

    public void clickContinue() { click(continueBtn); }

    public boolean isOnCheckoutStepTwo() {
        WaitUtils.waitForVisible(driver, By.id("checkout_summary_container"));
        return driver.getCurrentUrl().contains("checkout-step-two");
    }

    public String getOrderTotal() { return getText(orderTotal); }
    public void   clickFinish()   { click(finishBtn); }
}
