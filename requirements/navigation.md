# Navigation

Feature file: `src/test/resources/features/navigation.feature` (new)
Page: Account Services menu, left panel after login
Precondition: logged in (Background: CommonSteps)

@sanity @positive @TC12 @testng4
Scenario Outline: Each Account Services link opens its page
1. Click "<link>" in Account Services
2. Verify the page shows heading "<heading>"
3. Verify no error message is shown

Examples:
| link                | heading             |
| Open New Account    | Open New Account     |
| Accounts Overview   | Accounts Overview    |
| Transfer Funds      | Transfer Funds       |
| Bill Pay            | Bill Payment Service |
| Find Transactions   | Find Transactions    |
| Update Contact Info | Update Profile       |
| Request Loan        | Apply for a Loan     |
