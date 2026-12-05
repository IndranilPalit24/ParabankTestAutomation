Status: APPROVED

# Transfer Funds

Precondition: logged in (Background: CommonSteps)

Accounts: From account 28218, To account 28107

@positive
Scenario: Transfer an amount within the available balance
1. Open Accounts Overview from the left menu
2. Read and remember the Available Amount of account 28218
3. Open account 28218
4. Open Transfer Funds from the left menu
5. Enter amount 30
6. Select From Account 28218
7. Select To Account 28107
8. Click Transfer
   Expect: "$30.00 has been transferred from account #28218 to account #28107."
9. Open Accounts Overview from the left menu
   Expect: Available Amount of account 28218 decreased by exactly $30.00 from its remembered amount

@negative
Scenario: Transfer more than the available balance
1. Open Accounts Overview from the left menu
2. Read and remember the Available Amount of account 28218
3. Open account 28218
4. Open Transfer Funds from the left menu
5. Enter an amount equal to the remembered Available Amount plus 100
6. Select From Account 28218
7. Select To Account 28107
8. Click Transfer
   Expect: An error is shown and the transfer is unsuccessful

Negative case decision: ParaBank did not show an error. After the positive $30.00 transfer, account 28218 had $13.00 available. The $113.00 transfer was accepted and the site showed "$113.00 has been transferred from account #28218 to account #28107." The account overview then showed a -$100.00 balance and $0.00 available for account 28218, and $143.00 for account 28107.
