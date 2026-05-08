package com.ejada.pages;

import com.ejada.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** Page Object for the Order Confirmation (checkout-complete) page. */
public class OrderConfirmationPage extends BasePage {

    @FindBy(className = "complete-header")  private WebElement header;
    @FindBy(className = "complete-text")    private WebElement subText;
    @FindBy(id = "back-to-products")        private WebElement backBtn;

    public OrderConfirmationPage(WebDriver driver) { super(driver); }

    public boolean isOrderConfirmed() {
        WaitUtils.waitForVisible(driver, By.className("checkout_complete_container"));
        return driver.getCurrentUrl().contains("checkout-complete");
    }

    public String getConfirmationHeader() { return getText(header); }
    public String getConfirmationText()   { return getText(subText); }
    public void   backToProducts()        { click(backBtn); }
}
