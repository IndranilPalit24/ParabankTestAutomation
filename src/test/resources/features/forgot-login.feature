Feature: Forgot Login Info

  Background:
    Given User opens the Para Bank application

  @regression @negative @TC20 @testng10
  Scenario: Customer lookup with all fields empty
    When User clicks "Forgot login info?" in Customer Login
    And User clicks the Find My Login Info button
    Then User should see the required message for each customer lookup field
