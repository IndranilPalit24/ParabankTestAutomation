Feature: Update Contact Info

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @sanity @positive @TC13 @testng5
  Scenario: Update the phone number
    When Click "Update Contact Info" in Account Services
    And User captures the pre-filled customer contact details
    And User remembers the current Phone # number
    And User changes Phone # to "8888888888"
    And User clicks "Update Profile"
    And User captures the profile update confirmation
    And Click "Update Contact Info" in Account Services
    And User captures the Phone # from the reopened profile
    And User restores the remembered Phone # number
    And User clicks "Update Profile" to clean up
    And Click "Update Contact Info" in Account Services
    And User captures the Phone # after cleanup
    Then the profile form should have been pre-filled with customer details
    And the profile update confirmation should be shown
    And the saved Phone # should be "8888888888"
    And the original Phone # should be restored
