Feature: Login Feature of the Para Bank Application

  Background:
    Given User opens the Para Bank application

  @positive
  Scenario: Successful Login with Valid Credentials
    When User enters valid username and password
    And User Clicks on Login Button
    Then User should be Redirected to the Main Page of the Para Bank Application

  @negative
  Scenario: Unsuccessful Login with Invalid Credentials
    When User enters invalid username and password
    And User Clicks on Login Button
    Then User should see an error message indicating invalid login credentials
