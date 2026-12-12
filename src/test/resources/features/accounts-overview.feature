Feature: Accounts Overview

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @positive @smoke @TC02 @testng1
  Scenario: View all accounts and balances
    When User opens Accounts Overview from left menu
    Then User should see the Accounts Overview heading
    And User should see the Account, Balance*, and Available Amount columns
    And User should see all nonempty monetary cells in currency format
    And User should see Total balance equal the sum of account balances
    And User should see the balance note under the table
