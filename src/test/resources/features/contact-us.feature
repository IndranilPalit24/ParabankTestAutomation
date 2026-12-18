Feature: Contact Us

  Background:
    Given User opens the Para Bank application

  @regression @negative @TC21 @testng10
  Scenario: Customer care form with all fields empty
    When User clicks "contact" in the header
    And User clicks the Send to Customer Care button
    Then User should see the required message for each customer care field
