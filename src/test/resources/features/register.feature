Feature: Register a new customer

  Background:
    Given User opens the Para Bank application

  @sanity @positive @TC14 @testng9
  Scenario: Register a new user
    When User clicks "Register" in Customer Login
    And User enters registration first name "Test"
    And User enters registration last name "User"
    And User enters registration address "1 Test Street"
    And User enters registration city "Pune"
    And User enters registration state "MH"
    And User enters registration zip code "411001"
    And User enters registration SSN "123-45-6789"
    And User enters a new unique registration username
    And User enters registration password "Test@123"
    And User enters registration confirm password "Test@123"
    And User clicks the Register button
    Then User should see the welcome heading for the new username
    And User should see the account created message

  @regression @negative @TC17 @testng9
  Scenario: Register with all fields empty
    When User clicks "Register" in Customer Login
    And User clicks the Register button
    Then User should see the required message for each registration field
    And User should not see a required message for Phone #

  @regression @negative @TC18 @testng9
  Scenario: Register with passwords that do not match
    When User clicks "Register" in Customer Login
    And User enters registration first name "Test"
    And User enters registration last name "User"
    And User enters registration address "1 Test Street"
    And User enters registration city "Pune"
    And User enters registration state "MH"
    And User enters registration zip code "411001"
    And User enters registration SSN "123-45-6789"
    And User enters a new unique registration username
    And User enters registration password "Dummy123"
    And User enters registration confirm password "Different456"
    And User clicks the Register button
    Then User should see the passwords did not match message

  @regression @negative @TC19 @testng9
  Scenario: Register with a username that already exists
    Given a new user is already registered and logged out
    When User clicks "Register" in Customer Login
    And User enters registration first name "Test"
    And User enters registration last name "User"
    And User enters registration address "1 Test Street"
    And User enters registration city "Pune"
    And User enters registration state "MH"
    And User enters registration zip code "411001"
    And User enters registration SSN "123-45-6789"
    And User enters the already registered username
    And User enters registration password "Dummy123"
    And User enters registration confirm password "Dummy123"
    And User clicks the Register button
    Then User should see the username already exists message
