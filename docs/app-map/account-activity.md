# Account Activity

URL: `https://parabank.parasoft.com/parabank/activity.htm?id=<account-number>`

Precondition: logged in (Background: CommonSteps)

The scenario first uses the existing Open New Account steps and page methods to create a SAVINGS account funded from an account with at least `$100.00` available. The opened account number link on that confirmation is already represented by `OpenAccountPage.newAccountNumberLink`; reuse that existing locator through a page method to open it.

| Step | Element | Role | Accessible name | Java locator or EXISTING | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Open Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink` via `CommonSteps` | click-submit | Element appears → Accounts Overview table | Yes |
| Remember eligible funding account and balance | Account rows | row | Dynamic account number | EXISTING: `AccountsOverviewPage.accountTableRows` | select first row with at least `$100.00` available and remember its Balance* | element appears | Dynamic |
| Open New Account, choose SAVINGS and first funding account, submit | Existing form elements | combobox/button | Account type, funding account, Open New Account | EXISTING: `OpenAccountPage.accountTypeDropdown`, `fundingAccountDropdown`, `openNewAccountButton` | select, select, click-submit | element appears → Account Opened heading | Yes |
| Capture confirmation and open its new account link | Confirmation link | link | Dynamic new account number | EXISTING: `OpenAccountPage.newAccountNumberLink` via `OpenAccountPage` | click-submit | URL change → waitForURL **/activity.htm*** | Yes |
| Read Account Details heading | Page heading | heading | Account Details | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Details"))` | read | element appears | Yes |
| Read account number | Account number value | cell | — | `page.locator("#accountId")` | read | element appears | Yes |
| Read account type | Account type value | cell | — | `page.locator("#accountType")` | read | element appears | Yes |
| Read balance | Balance value | cell | — | `page.locator("#balance")` | read | element appears | Yes |
| Read available balance | Available value | cell | — | `page.locator("#availableBalance")` | read | element appears | Yes |
| Check Activity Period options | Activity Period dropdown | combobox | No accessible name | `page.locator("#month")` | read option labels/values | element appears | Yes |
| Check Type options | Type dropdown | combobox | No accessible name | `page.locator("#transactionType")` | read option labels/values | element appears | Yes |
| Read transaction | Transaction table | table | — | `page.locator("#transactionTable")` | read header and data row cells | element appears | Yes |

## Dropdown options

| Dropdown | Visible option | Value |
|---|---|---|
| `#month` (Activity Period) | All | All |
| `#month` (Activity Period) | January through December | Each month name |
| `#transactionType` (Type) | All | All |
| `#transactionType` (Type) | Credit | Credit |
| `#transactionType` (Type) | Debit | Debit |

Both filters have visible adjacent text labels, but no associated accessible name. Use their stable IDs.

## Expected results

| Expect | Exact text / observed result | Java locator | Wait before reading |
|---|---|---|---|
| Account Details | Heading `Account Details`; Account Number `14121`; Account Type `SAVINGS`; Balance `$100.00`; Available `$100.00` | Heading locator above; `#accountId`, `#accountType`, `#balance`, `#availableBalance` | element appears |
| Activity Period options | `All`, `January`, `February`, `March`, `April`, `May`, `June`, `July`, `August`, `September`, `October`, `November`, `December` | `page.locator("#month")` | element appears |
| Type options | `All`, `Credit`, `Debit` | `page.locator("#transactionType")` | element appears |
| Transaction | Exactly one data row with date `12-12-2026`, transaction `Funds Transfer Received`, blank Debit, and Credit `$100.00` | `page.locator("#transactionTable tbody tr")` | element appears |

The observed transaction date `12-12-2026` matched the current date during exploration. Account number and date must be read or derived dynamically in the test.

## Notes

- The account details and transaction table appeared after the confirmation account-number link navigated to `/activity.htm?id=14121`.
- No dialogs, frames, or popups were involved.
- The account opening succeeded and the new account was created for this exploration. The confirmation page also displayed `An internal error has occurred and has been logged.` after the success content; despite this extra message, the account was created and the account activity page showed the requested details and transaction.
- Observed dynamic account number `14121` and funding account `13788` are exploration data only; do not hardcode them.
