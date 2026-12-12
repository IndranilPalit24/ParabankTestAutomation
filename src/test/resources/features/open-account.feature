Feature: Open New Account

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @smoke @positive @TC03 @testng2
  Scenario: Open a new SAVINGS account
    Given User opens Accounts Overview from left menu
    And User remembers an eligible funding account and its balance
    When User opens "Open New Account" in Account Services
    And User selects account type "SAVINGS"
    And User selects the funding account
    And User submits the Open New Account form
    And User captures the account opening confirmation
    And User opens Accounts Overview from left menu
    Then User should see the account opening confirmation
    And User should see the new account balance is $100.00
    And User should see the funding account balance decreased by $100.00
