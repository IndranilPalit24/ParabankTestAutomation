Feature: Account Activity

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @sanity @positive @TC08 @testng1
  Scenario: Open account details from the new account link
    Given User opens Accounts Overview from left menu
    And User remembers an eligible funding account and its balance
    When User opens "Open New Account" in Account Services
    And User selects account type "SAVINGS"
    And User selects the funding account
    And User submits the Open New Account form
    And User captures the account opening confirmation
    And User opens the new account number link on the confirmation page
    Then User sees the Account Details heading
    And User sees the account number matches the newly opened account
    And User sees the account type is SAVINGS
    And User sees the account balance is $100.00
    And User sees the available balance is $100.00
    And User sees Activity Period options for All and every month
    And User sees transaction Type options for All, Credit, and Debit
    And User sees exactly one transaction
    And User sees the transaction date is today
    And User sees the transaction description is Funds Transfer Received
    And User sees the transaction Debit is blank
    And User sees the transaction Credit is $100.00
