package com.ejada.pages;

import com.ejada.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/** Page Object for the product listing (inventory) page. */
public class InventoryPage extends BasePage {

    @FindBy(className = "title")                              private WebElement pageTitle;
    @FindBy(id = "shopping_cart_container")                   private WebElement cartIcon;
    @FindBy(className = "shopping_cart_badge")                private WebElement cartBadge;
    @FindBy(css = ".inventory_item:first-child button")       private WebElement firstAddBtn;
    @FindBy(css = ".inventory_item:first-child .inventory_item_name") private WebElement firstName;

    public InventoryPage(WebDriver driver) { super(driver); }

    public boolean isOnInventoryPage() {
        WaitUtils.waitForVisible(driver, By.className("inventory_list"));
        return driver.getCurrentUrl().contains("inventory");
    }

    public String getPageTitle()        { return getText(pageTitle); }

    public String addFirstProductToCart() {
        String name = getText(firstName);
        click(firstAddBtn);
        return name;
    }

    public int getCartItemCount() {
        try { return Integer.parseInt(getText(cartBadge)); } catch (Exception e) { return 0; }
    }

    public void openCart() { click(cartIcon); }
}
