Feature: Bill Pay

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @smoke @positive @TC05 @testng4
  Scenario: Pay a bill to a valid payee
    When User opens Accounts Overview from left menu
    And User remembers an Accounts Overview account with at least $5.00 available
    And User clicks "Bill Pay" in Account Services
    And User enters payee name "Electric Co"
    And User enters payee street address "1 Power Street"
    And User enters payee city "Pune"
    And User enters payee state "MH"
    And User enters payee zip code "411001"
    And User enters payee phone number "9999999999"
    And User enters payee account number "12345"
    And User enters payee account verification number "12345"
    And User enters payment amount 5
    And User selects the remembered Accounts Overview account as From Account
    And User clicks Send Payment
    And User captures the bill payment completion heading and confirmation
    And User captures the additional bill payment success message
    And User opens Accounts Overview from left menu
    Then User should see the Bill Payment Complete heading
    And User should see the exact Bill Pay confirmation for the selected Accounts Overview account
    And User should see the additional bill payment success message
    And User should see the selected Accounts Overview account Balance* decreased by $5.00

  @regression @negative @TC25 @testng10
  Scenario: Bill pay with all fields empty
    When User clicks "Bill Pay" in Account Services
    And User clicks Send Payment
    Then User should see the required message for each bill pay field

  @regression @negative @TC26 @testng11
  Scenario: Bill pay with account numbers that do not match
    When User clicks "Bill Pay" in Account Services
    And User enters payee name "Electric Co"
    And User enters payee street address "1 Power Street"
    And User enters payee city "Pune"
    And User enters payee state "MH"
    And User enters payee zip code "411001"
    And User enters payee phone number "9999999999"
    And User enters payee account number "12345"
    And User enters payee account verification number "54321"
    And User enters payment amount 5
    And User clicks Send Payment
    Then User should see the account numbers do not match message
    And no bill payment should be completed
