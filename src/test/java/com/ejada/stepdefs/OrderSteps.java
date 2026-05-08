package com.ejada.stepdefs;

import com.ejada.pages.*;
import com.ejada.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import static org.assertj.core.api.Assertions.assertThat;

public class OrderSteps {

    private InventoryPage         inventoryPage;
    private CartPage              cartPage;
    private CheckoutPage          checkoutPage;
    private OrderConfirmationPage confirmPage;

    @When("I add the first product to the cart")
    public void addFirstProduct() {
        inventoryPage = new InventoryPage(DriverFactory.getDriver());
        inventoryPage.addFirstProductToCart();
    }

    @Then("the cart icon should show {string} item")
    public void cartShouldShow(String count) {
        inventoryPage = new InventoryPage(DriverFactory.getDriver());
        assertThat(inventoryPage.getCartItemCount()).as("Cart count").isEqualTo(Integer.parseInt(count));
    }

    @When("I open the cart")
    public void openCart() {
        inventoryPage = new InventoryPage(DriverFactory.getDriver());
        inventoryPage.openCart();
    }

    @Then("I should be on the cart page")
    public void onCartPage() {
        cartPage = new CartPage(DriverFactory.getDriver());
        assertThat(cartPage.isOnCartPage()).as("Cart page").isTrue();
    }

    @When("I proceed to checkout")
    public void proceedToCheckout() {
        cartPage = new CartPage(DriverFactory.getDriver());
        cartPage.proceedToCheckout();
    }

    @Then("I should be on the checkout step one page")
    public void onCheckoutStepOne() {
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        assertThat(checkoutPage.isOnCheckoutStepOne()).as("Checkout step 1").isTrue();
    }

    @When("I fill in my shipping details with first name {string}, last name {string}, and postal code {string}")
    public void fillShipping(String fn, String ln, String zip) {
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        checkoutPage.fillShippingInfo(fn, ln, zip);
    }

    @And("I click continue")
    public void clickContinue() {
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        checkoutPage.clickContinue();
    }

    @Then("I should be on the checkout step two page")
    public void onCheckoutStepTwo() {
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        assertThat(checkoutPage.isOnCheckoutStepTwo()).as("Checkout step 2").isTrue();
    }

    @And("I should see the order total")
    public void orderTotalVisible() {
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        assertThat(checkoutPage.getOrderTotal()).as("Order total").isNotBlank();
    }

    @When("I click the finish button")
    public void clickFinish() {
        checkoutPage = new CheckoutPage(DriverFactory.getDriver());
        checkoutPage.clickFinish();
    }

    @Then("I should see the order confirmation message {string}")
    public void orderConfirmed(String expected) {
        confirmPage = new OrderConfirmationPage(DriverFactory.getDriver());
        assertThat(confirmPage.isOrderConfirmed()).as("Confirmation page").isTrue();
        assertThat(confirmPage.getConfirmationHeader()).as("Confirmation header").isEqualTo(expected);
    }
}
