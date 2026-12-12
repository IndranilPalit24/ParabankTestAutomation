# Open New Account

Feature file: `src/test/resources/features/open-account.feature` (new)
Page: Open New Account (left menu, after login)
Precondition: logged in (Background: CommonSteps)
Data: account type SAVINGS; funding account = first Accounts Overview account with at least $100.00 available

@smoke @positive
Scenario: Open a new SAVINGS account
1. Open Accounts Overview and remember the balance of the funding account
2. Click "Open New Account" in Account Services
3. Select account type "SAVINGS"
4. Select the funding account
5. Click "Open New Account"
Expect: heading "Account Opened!"
Expect: message "Congratulations, your account is now open."
Expect: "Your new account number:" followed by the new account number as a link
6. Open Accounts Overview
Expect: the new account shows a balance of $100.00
Expect: the funding account balance decreased by exactly 100.00
