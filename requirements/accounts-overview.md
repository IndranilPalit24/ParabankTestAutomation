# Accounts Overview

Feature file: `src/test/resources/features/accounts-overview.feature` (new)
Page: Accounts Overview (left menu, after login)
Precondition: logged in (Background: CommonSteps)
Data: none — read the accounts shown on screen

@smoke @positive
Scenario: View all accounts and balances
1. Click "Accounts Overview" in Account Services
Expect: heading "Accounts Overview"
Expect: table columns "Account", "Balance*" and "Available Amount"
Expect: every amount is shown in $0.00 format
Expect: the "Total" row equals the sum of all account balances
Expect: note "*Balance includes deposits that may be subject to holds" under the table
