Feature: Account Services Navigation

  Background:
    Given User opens the Para Bank application
    And User is logged in to Para Bank

  @sanity @positive @TC12 @testng4
  Scenario Outline: Each Account Services link opens its page
    When Click "<link>" in Account Services
    Then the page shows heading "<heading>"
    And no error message is shown

    Examples:
      | link                | heading              |
      | Open New Account    | Open New Account     |
      | Accounts Overview   | Accounts Overview    |
      | Transfer Funds      | Transfer Funds       |
      | Bill Pay            | Bill Payment Service |
      | Find Transactions   | Find Transactions    |
      | Update Contact Info | Update Profile       |
      | Request Loan        | Apply for a Loan     |
