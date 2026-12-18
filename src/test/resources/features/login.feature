Feature: Login Feature of the Para Bank Application

  Background:
    Given User opens the Para Bank application

  @positive @login @smoke @TC01 @testng7
  Scenario: Successful Login with Valid Credentials
    When User enters valid username and password
    And User Clicks on Login Button
    Then User should be Redirected to the Main Page of the Para Bank Application

  @negative @login @smoke @TC16 @testng7
  Scenario: Unsuccessful Login with Invalid Credentials
    When User enters invalid username and password
    And User Clicks on Login Button
    Then User should see an error message indicating invalid login credentials

  @positive @login @smoke @TC07 @testng6
  Scenario: Log out ends the session
    When User enters valid username and password
    And User Clicks on Login Button
    And User clicks "Log Out" in Account Services
    Then the Customer Login panel should be shown
    And the Account Services menu should not be shown
    And Welcome text should not be shown

  @negative @login @regression @TC15 @testng10
  Scenario: Login with empty username and password
    When User leaves username and password empty
    And User Clicks on Login Button
    Then User should see the "Error!" heading
    And User should see the empty login error message
