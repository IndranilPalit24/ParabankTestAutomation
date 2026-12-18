Feature: Session

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @regression @negative @knownDefect @TC30 @testng8
  Scenario: Open an account page after logging out
    When User clicks "Log Out" in Account Services
    And User opens the Accounts Overview page address directly
    Then the account table should not be shown
    And User should not see the internal error message
