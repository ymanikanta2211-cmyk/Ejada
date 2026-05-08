package com.ejada.pages;

import com.ejada.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** Page Object for the shopping cart page. */
public class CartPage extends BasePage {

    @FindBy(id = "checkout")                           private WebElement checkoutBtn;
    @FindBy(css = ".cart_item .inventory_item_name")   private WebElement cartItemName;

    public CartPage(WebDriver driver) { super(driver); }

    public boolean isOnCartPage() {
        WaitUtils.waitForVisible(driver, By.id("cart_contents_container"));
        return driver.getCurrentUrl().contains("cart");
    }

    public String getCartItemName()  { return getText(cartItemName); }
    public void   proceedToCheckout(){ click(checkoutBtn); }
}
