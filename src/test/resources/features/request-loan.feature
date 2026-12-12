Feature: Request a Loan

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @smoke @positive @TC06 @testng5
  Scenario: Loan request is approved
    When User clicks "Request Loan" in Account Services
    And User enters loan amount 100
    And User enters down payment 10
    And User selects the first available funding account
    And User clicks "Apply Now"
    And User opens Accounts Overview from left menu
    Then User should see the "Loan Request Processed" heading
    And User should see the loan provider "Wealth Securities Dynamic Loans (WSDL)"
    And User should see the loan status "Approved"
    And User should see the approval message "Congratulations, your loan has been approved."
    And User should see the new loan account number confirmation
    And the new loan account should be listed in Accounts Overview

  @sanity @negative @TC11 @testng3
  Scenario: Loan request is denied when funds are too low
    When User clicks "Request Loan" in Account Services
    And User enters loan amount 100000
    And User enters down payment 10
    And User selects the first available funding account
    And User clicks "Apply Now"
    Then User should see the denied loan request heading
    And User should see the loan provider "Wealth Securities Dynamic Loans (WSDL)"
    And User should see the loan status "Denied"
    And User should see the denial message "We cannot grant a loan in that amount with your available funds."

  @regression @negative @knownDefect @TC29 @testng7
  Scenario: Loan request with empty fields
    When User clicks "Request Loan" in Account Services
    And User clears the Loan Amount and Down Payment fields
    And User submits the empty loan request
    Then User should see the empty submission error outcome
    And User should see validation feedback for Loan Amount
    And User should see validation feedback for Down Payment
    And no loan should be processed for the empty request
