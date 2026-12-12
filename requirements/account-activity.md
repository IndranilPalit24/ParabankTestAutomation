# Account Activity

Feature file: `src/test/resources/features/account-activity.feature` (new)
Page: Account Activity (opened by clicking an account number in Accounts Overview)
Precondition: logged in (Background: CommonSteps)
Data: open a new SAVINGS account funded from an account with at least $100.00 available using the existing Open New Account flow.

@sanity @positive
Scenario: Open account details from the new account link
1. User opens Accounts Overview from left menu
2. User remembers an eligible funding account and its balance
3. User opens "Open New Account" in Account Services
4. User selects account type "SAVINGS"
5. User selects the funding account
6. User submits the Open New Account form
7. User captures the account opening confirmation
8. Click the new account number link on the confirmation page
Expect: Account Details shows Account Number = the new account, Account Type "SAVINGS", Balance "$100.00", Available "$100.00"
Expect: Activity Period filter offers "All" and January to December
Expect: Type filter offers "All", "Credit" and "Debit"
Expect: one transaction row dated today, "Funds Transfer Received", Credit $100.00
