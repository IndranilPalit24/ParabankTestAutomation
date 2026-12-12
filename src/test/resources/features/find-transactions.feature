Feature: Find Transactions

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @sanity @positive @TC10 @testng2
  Scenario: Find a transfer by amount
    When User opens Accounts Overview from left menu
    And User remembers the first two account numbers and Balance* amounts
    And User opens Transfer Funds from left menu
    And User enters amount 10
    And User selects the remembered first account as From Account
    And User selects the remembered second account as To Account
    And User clicks Transfer
    And User clicks "Find Transactions" in Account Services
    And User selects the remembered first account in Find Transactions
    And User enters "10" in "Find by Amount"
    And User clicks the FIND TRANSACTIONS button under "Find by Amount"
    Then User should see the Transaction Results heading
    And User should see today's Funds Transfer Sent transaction with Debit $10.00 and blank Credit

  @regression @negative @TC27 @testng5
  Scenario: Find by an empty transaction ID
    When User clicks "Find Transactions" in Account Services
    And User leaves "Find by Transaction ID" empty
    And User clicks the FIND TRANSACTIONS button under "Find by Transaction ID"
    Then User should see the invalid transaction ID message

  @regression @negative @TC28 @testng6
  Scenario: Find by a date in the wrong format
    When User clicks "Find Transactions" in Account Services
    And User enters "2026/12/12" in "Find by Date"
    And User clicks the FIND TRANSACTIONS button under "Find by Date"
    Then User should see the invalid transaction date message
