Feature: Transfer Funds

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @positive @smoke @login
  Scenario: Transfer an amount within the available balance
    When User opens Accounts Overview from left menu
    And User remembers Available Amount for the source account
    And User opens the source account
    And User opens Transfer Funds from left menu
    And User enters amount 30
    And User selects the source account as From Account
    And User selects the destination account as To Account
    And User clicks Transfer
    Then User should see transfer confirmation for amount 30 from the source account to the destination account
    And User opens Accounts Overview from left menu
    Then User should see Available Amount for the source account decreased by 30

  @negative @smoke @login @knownDefect @TC24 @testng7
  Scenario: Transfer more than the available balance
    When User opens Accounts Overview from left menu
    And User remembers Available Amount for the source account
    And User opens the source account
    And User opens Transfer Funds from left menu
    And User enters an amount equal to the remembered Available Amount plus 100
    And User selects the source account as From Account
    And User selects the destination account as To Account
    And User clicks Transfer
    Then User should see the over-available transfer was rejected

  @smoke @positive @TC04 @testng3
  Scenario: Transfer an amount between own accounts
    When User opens Accounts Overview from left menu
    And User remembers the first two account numbers and Balance* amounts
    And User opens Transfer Funds from left menu
    And User enters amount 10
    And User selects the remembered first account as From Account
    And User selects the remembered second account as To Account
    And User clicks Transfer
    And User captures the transfer completion heading and confirmation
    And User opens Accounts Overview from left menu
    Then User should see the transfer completion heading
    And User should see the exact transfer confirmation for the remembered accounts
    And User should see the first account Balance* decreased by 10.00
    And User should see the second account Balance* increased by 10.00

  @negative @regression @knownDefect @TC22 @testng11
  Scenario: Transfer with an empty amount
    When User opens Accounts Overview from left menu
    And User remembers the first two account numbers and Balance* amounts
    And User opens Transfer Funds from left menu
    And User leaves the transfer amount empty
    And User selects the remembered first account as From Account
    And User selects the remembered second account as To Account
    And User clicks Transfer
    Then the transfer should not be completed
    And User should not see the internal error message

  @negative @regression @knownDefect @TC23 @testng11
  Scenario: Transfer with a non-numeric amount
    When User opens Accounts Overview from left menu
    And User remembers the first two account numbers and Balance* amounts
    And User opens Transfer Funds from left menu
    And User enters the non-numeric transfer amount "abc"
    And User selects the remembered first account as From Account
    And User selects the remembered second account as To Account
    And User clicks Transfer
    Then the transfer should not be completed
    And User should not see the internal error message
