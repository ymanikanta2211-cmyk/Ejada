@ui @order
Feature: SauceDemo Product Order Flow
  As a logged-in user I want to complete a full purchase flow.

  Background:
    Given I am on the SauceDemo login page
    And I login with username "standard_user" and password "secret_sauce"
    And I should be redirected to the inventory page

  @smoke @full_order
  Scenario: User completes a full product order successfully
    When I add the first product to the cart
    Then the cart icon should show "1" item
    When I open the cart
    Then I should be on the cart page
    When I proceed to checkout
    Then I should be on the checkout step one page
    When I fill in my shipping details with first name "John", last name "Doe", and postal code "12345"
    And I click continue
    Then I should be on the checkout step two page
    And I should see the order total
    When I click the finish button
    Then I should see the order confirmation message "Thank you for your order!"
