# Navigation

Feature file: `src/test/resources/features/navigation.feature` (new)
Page: Account Services menu, left panel after login
Precondition: logged in (Background: CommonSteps)

@sanity @positive
Scenario Outline: Each Account Services link opens its page
1. Click "<link>" in Account Services
Expect: the page shows heading "<heading>" and no error message

Examples:
| link                | heading              |
| Open New Account     | Open New Account      |
| Accounts Overview    | Accounts Overview     |
| Transfer Funds       | Transfer Funds        |
| Bill Pay             | Bill Payment Service  |
| Find Transactions    | Find Transactions     |
| Update Contact Info  | (explore real heading)|
| Request Loan         | (explore real heading)|
