# Find Transactions

Feature file: `src/test/resources/features/find-transactions.feature` (new)
Page: Find Transactions (`/findtrans.htm`, left menu after login)
Precondition: logged in (Background: CommonSteps)

@sanity @positive
Scenario: Find a transfer by amount
1. User opens Accounts Overview from left menu
2. User remembers the first two account numbers and Balance* amounts
3. User opens Transfer Funds from left menu
4. User enters amount 10
5. User selects the remembered first account as From Account
6. User selects the remembered second account as To Account
7. User clicks Transfer
8. User clicks "Find Transactions" in Account Services
9. User selects the remembered first account in Find Transactions
10. User enters "10" in "Find by Amount"
11. User clicks the FIND TRANSACTIONS button under "Find by Amount"
Expect: heading "Transaction Results"
Expect: a row dated today with "Funds Transfer Sent" and Debit $10.00

@regression @negative
Scenario: Find by an empty transaction ID
1. User clicks "Find Transactions" in Account Services
2. User leaves "Find by Transaction ID" empty
3. User clicks the FIND TRANSACTIONS button under "Find by Transaction ID"
Expect: message "Invalid transaction ID" next to the field

@regression @negative
Scenario: Find by a date in the wrong format
1. User clicks "Find Transactions" in Account Services
2. User enters "2026/12/12" in "Find by Date"
3. User clicks the FIND TRANSACTIONS button under "Find by Date"
Expect: message "Invalid date format" next to the field
