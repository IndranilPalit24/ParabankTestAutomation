Feature: Transfer Funds

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @positive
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

  @negative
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
