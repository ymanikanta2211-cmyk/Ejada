@ui @login
Feature: SauceDemo Login Scenarios
  As a SauceDemo user I want login to behave correctly for all credential types.

  Background:
    Given I am on the SauceDemo login page

  @smoke @valid_login
  Scenario: Successful login with standard user
    When I login with username "standard_user" and password "secret_sauce"
    Then I should be redirected to the inventory page
    And the page title should be "Products"

  @valid_login
  Scenario: Successful login with performance glitch user
    When I login with username "performance_glitch_user" and password "secret_sauce"
    Then I should be redirected to the inventory page

  @valid_login
  Scenario: Successful login with problem user
    When I login with username "problem_user" and password "secret_sauce"
    Then I should be redirected to the inventory page

  @invalid_login
  Scenario: Login fails with invalid username
    When I login with username "invalid_user" and password "secret_sauce"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"

  @invalid_login
  Scenario: Login fails with wrong password
    When I login with username "standard_user" and password "wrong_password"
    Then I should see the error message "Epic sadface: Username and password do not match any user in this service"

  @invalid_login
  Scenario: Login fails with empty username
    When I login with username "" and password "secret_sauce"
    Then I should see the error message "Epic sadface: Username is required"

  @invalid_login
  Scenario: Login fails with empty password
    When I login with username "standard_user" and password ""
    Then I should see the error message "Epic sadface: Password is required"

  @invalid_login
  Scenario: Login fails with both fields empty
    When I login with username "" and password ""
    Then I should see the error message "Epic sadface: Username is required"

  @locked_out
  Scenario: Login fails for locked out user
    When I login with username "locked_out_user" and password "secret_sauce"
    Then I should see the error message "Epic sadface: Sorry, this user has been locked out."
