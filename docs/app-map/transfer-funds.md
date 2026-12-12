# Transfer Funds App Map

Precondition: logged in (Background: CommonSteps)

## Pages visited

- `https://parabank.parasoft.com/parabank/index.htm` — login page; configured test user logged in successfully.
- `https://parabank.parasoft.com/parabank/overview.htm` — Accounts Overview.
- `https://parabank.parasoft.com/parabank/activity.htm?id=28218` — Account Activity for account 28218.
- `https://parabank.parasoft.com/parabank/transfer.htm` — Transfer Funds and transfer confirmation.

## Locator map

| Step | Element | Role | Accessible name | Java locator | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Open Accounts Overview | Left-menu link | link | Accounts Overview | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Accounts Overview"))` | click-submit | URL change → `waitForURL **/overview.htm` | Yes |
| Read and remember Available Amount for the source account | Available Amount cell in the account row with the highest available amount | cell | Amount shown in the Available Amount column | Existing `AccountsOverviewPage.getAccountTableRows()` | read | element appears | Dynamic |
| Open the selected source account | Account link | link | Dynamic account number | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(accountNumber))` | click-submit | URL change → `waitForURL **/activity.htm*` | Dynamic |
| Open Transfer Funds | Left-menu link | link | Transfer Funds | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Transfer Funds"))` | click-submit | URL change → `waitForURL **/transfer.htm` | Yes |
| Enter transfer amount | Amount field | textbox | Amount | `page.locator("#amount")` | fill | auto-wait | Yes |
| Select From Account | From Account dropdown | combobox | From account # | `page.locator("#fromAccountId")` | select | auto-wait | Yes |
| Select To Account | To Account dropdown | combobox | to account # | `page.locator("#toAccountId")` | select | auto-wait | Yes |
| Submit transfer | Transfer button | button | Transfer | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Transfer"))` | click-submit | element appears → Transfer Complete heading | Yes |
| Read transfer outcome | Transfer completion heading | heading | Transfer Complete! | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transfer Complete!"))` | read | element appears | Yes |
| Read transfer confirmation | Transfer confirmation paragraph | paragraph | Dynamic transfer confirmation | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("has been transferred"))` | read | element appears | Yes |

The source account is chosen dynamically as the account with the highest Available Amount. The destination is another listed account; the test uses the account numbers returned by Accounts Overview.

## Dropdown options

Both transfer dropdowns displayed the same choices:

| Dropdown | Options (label/value) | Initial selection |
|---|---|---|
| From Account | 28107 / 28107; 28218 / 28218 | 28107 |
| To Account | 28107 / 28107; 28218 / 28218 | 28107 |

## Observed messages and results

| Flow | Exact text / result | Locator | Wait before reading |
|---|---|---|---|
| Positive transfer | `$30.00 has been transferred from account #28218 to account #28107.` | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("has been transferred"))` | element appears |
| Both successful submissions | `See Account Activity for more details.` | Text paragraph | element appears |
| Negative over-available transfer | No error appeared. Instead: `$113.00 has been transferred from account #28218 to account #28107.` | Transfer confirmation paragraph | element appears |
| Positive balance check | Available Amount changed from `$43.00` to `$13.00` | Account row Available Amount cell | element appears |
| Post-negative balance | Account 28218 showed balance `-$100.00`, Available Amount `$0.00`; account 28107 showed `$143.00` | Account overview table cells | element appears |

## Notes

- The negative flow was executed after the positive flow, so its starting Available Amount was `$13.00`; the submitted amount was `$113.00` (remembered amount plus `$100.00`).
- ParaBank accepted the `$113.00` transfer from a positive balance of `$13.00` and did not display an error.
- The source account for the original transfer scenarios is now selected dynamically from the account rows with the highest Available Amount, rather than assuming a fixed account number.

## Additional scenario: transfer between the first two accounts

### Pages visited

- `https://parabank.parasoft.com/parabank/overview.htm` — read the first two account numbers and Balance* amounts.
- `https://parabank.parasoft.com/parabank/transfer.htm` — select first and second accounts, transfer `$10.00`.
- `https://parabank.parasoft.com/parabank/overview.htm` — verify both Balance* values changed.

### Locator map

| Step | Element | Role | Accessible name | Java locator or EXISTING | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Open Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink`, via `CommonSteps` | click-submit | URL remains `/overview.htm`; table appears | Yes |
| Read first two account balances | Account rows | table rows/cells | Dynamic account numbers and balances | EXISTING: `AccountsOverviewPage.accountTableRows` (`#accountTable tbody tr`) | read first two account numbers and Balance* cells | element appears | Rows are dynamic |
| Open Transfer Funds | Left-menu link | link | Transfer Funds | EXISTING: `AccountsOverviewPage.transferFundsLink` | click-submit | URL change → `waitForURL **/transfer.htm` | Yes |
| Enter transfer amount | Amount field | textbox | Amount | EXISTING: `page.locator("#amount")` | fill | auto-wait | Yes |
| Select From Account | From Account dropdown | combobox | From account # | EXISTING: `page.locator("#fromAccountId")` | select using first remembered account number | auto-wait | Yes |
| Select To Account | To Account dropdown | combobox | to account # | EXISTING: `page.locator("#toAccountId")` | select using second remembered account number | auto-wait | Yes |
| Submit transfer | Transfer button | button | Transfer | EXISTING: `TransferFundsPage.transferButton` | click-submit | Element appears → Transfer Complete heading | Yes |
| Capture confirmation | Transfer completion heading | heading | Transfer Complete! | EXISTING: `TransferFundsPage.transferCompleteHeading` | read/capture | element appears | Yes |
| Capture confirmation | Transfer confirmation paragraph | paragraph | Dynamic transfer confirmation | EXISTING: `TransferFundsPage.transferConfirmationMessage` | read/capture | element appears | Yes |
| Return to Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink`, via `CommonSteps` | click-submit | URL change → `waitForURL **/overview.htm` | Yes |
| Verify changed balances | Account rows | table rows/cells | Dynamic account numbers and Balance* values | EXISTING: `AccountsOverviewPage.accountTableRows` | read rows identified by remembered account numbers | element appears | Rows are dynamic |

Both account dropdowns expose the dynamic account number as both the option label and value; their options match the rows on Accounts Overview. No account number is fixed in the new scenario.

### Observed result

Before the transfer, the first two accounts showed `15342 | $295.50` and `15564 | $110.00`. After selecting these as From and To and submitting `10`, the exact confirmation was:

`$10.00 has been transferred from account #15342 to account #15564.`

The page also displayed `See Account Activity for more details.` The heading was `Transfer Complete!`. Returning to Accounts Overview showed first account balance `$285.50` and second account balance `$120.00`; each changed by exactly `$10.00` in the expected direction.

These are exploration observations only. The test must capture the first two account numbers/balances dynamically before transfer and compare them against the matching rows after transfer. Exploration changed the live test account balances by transferring `$10.00` from the first account to the second.
