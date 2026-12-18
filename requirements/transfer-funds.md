Status: APPROVED

# Transfer Funds

Precondition: logged in (Background: CommonSteps)

Accounts: Select the source with the highest Available Amount and a different listed destination account. Do not hardcode account numbers.

@positive
Scenario: Transfer an amount within the available balance
1. Open Accounts Overview from the left menu
2. Read and remember the Available Amount of the source account
3. Open the source account
4. Open Transfer Funds from the left menu
5. Enter amount 30
6. Select the remembered source account as From Account
7. Select the remembered destination account as To Account
8. Click Transfer
   Expect: the confirmation names the remembered source and destination accounts.
9. Open Accounts Overview from the left menu
   Expect: Available Amount of the source account decreased by exactly $30.00 from its remembered amount

@negative
Scenario: Transfer more than the available balance
1. Open Accounts Overview from the left menu
2. Read and remember the Available Amount of the source account
3. Open the source account
4. Open Transfer Funds from the left menu
5. Enter an amount equal to the remembered Available Amount plus 100
6. Select the remembered source account as From Account
7. Select the remembered destination account as To Account
8. Click Transfer
   Expect: An error is shown and the transfer is unsuccessful

Negative case decision: ParaBank did not show an error. After the positive $30.00 transfer, account 28218 had $13.00 available. The $113.00 transfer was accepted and the site showed "$113.00 has been transferred from account #28218 to account #28107." The account overview then showed a -$100.00 balance and $0.00 available for account 28218, and $143.00 for account 28107.

## Additional scenario: Transfer an amount between own accounts

Feature file: `src/test/resources/features/transfer-funds.feature` (existing; add this scenario only)
Page: Transfer Funds (left menu, after login)
Data: amount 10; from = first account, to = second account (do not hardcode account numbers)

@smoke @positive
Scenario: Transfer an amount between own accounts
1. Open Accounts Overview and remember the balances of the from and to accounts
2. Click "Transfer Funds" in Account Services
3. Enter amount 10
4. Select the from account
5. Select the to account
6. Click "Transfer"
Expect: heading "Transfer Complete!"
Expect: message "$10.00 has been transferred from account #<from> to account #<to>."
7. Open Accounts Overview
Expect: from account balance decreased by exactly 10.00
Expect: to account balance increased by exactly 10.00

@regression @negative @knownDefect @TC22 @testng11 — Transfer with an empty amount
@regression @negative @knownDefect @TC23 @testng11 — Transfer with amount "abc"
Expect: no transfer, and a validation message instead of the internal error.
KNOWN DEFECT (observed 2026-12-18): server answers 400 to POST services_proxy/bank/transfer and the page shows
"Error!" / "An internal error has occurred and has been logged."
