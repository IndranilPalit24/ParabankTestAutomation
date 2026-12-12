Feature: Login Feature of the Para Bank Application

  Background:
    Given User opens the Para Bank application

  @positive @login @smoke
  Scenario: Successful Login with Valid Credentials
    When User enters valid username and password
    And User Clicks on Login Button
    Then User should be Redirected to the Main Page of the Para Bank Application

  @negative @login @smoke
  Scenario: Unsuccessful Login with Invalid Credentials
    When User enters invalid username and password
    And User Clicks on Login Button
    Then User should see an error message indicating invalid login credentials

  @positive @login @smoke
  Scenario: Log out ends the session
    When User enters valid username and password
    And User Clicks on Login Button
    And User clicks "Log Out" in Account Services
    Then the Customer Login panel should be shown
    And the Account Services menu should not be shown
    And Welcome text should not be shown
