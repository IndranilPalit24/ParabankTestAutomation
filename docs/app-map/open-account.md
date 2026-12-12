# Open New Account

URL: `https://parabank.parasoft.com/parabank/openaccount.htm`

Precondition: logged in (Background: CommonSteps)

| Step | Element | Role | Accessible name | Java locator or EXISTING | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Open Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink` via `CommonSteps` | click-submit | URL remains /overview.htm; overview table visible | Yes |
| Remember funding account | Account row and Available Amount cell | table row/cell | Dynamic account number | EXISTING: `AccountsOverviewPage.accountTableRows` (`#accountTable tbody tr`) | select the first account with at least `$100.00` available; remember account number and Balance* | element appears | Dynamic |
| Open New Account | Left-menu link | link | Open New Account | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Open New Account"))` | click-submit | URL change → waitForURL **/openaccount.htm** | Yes |
| Select account type | Account type dropdown | combobox | No accessible name | `page.locator("#type")` | select | auto-wait | Yes |
| Select funding account | Funding account dropdown | combobox | No accessible name | `page.locator("#fromAccountId")` | select | auto-wait | Yes |
| Submit account opening | Open New Account button | button | Open New Account | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Open New Account"))` | click-submit | Element appears → Account Opened heading | Yes |
| Read confirmation | Account opened heading | heading | Account Opened! | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Opened!"))` | read/capture | element appears | Yes |
| Read confirmation | Confirmation message | text | Congratulations, your account is now open. | `page.getByText("Congratulations, your account is now open.")` | read/capture | element appears | Yes |
| Read confirmation | New account number link | link in confirmation paragraph | Dynamic account number | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Your new account number:")).getByRole(AriaRole.LINK)` | read/capture link text | element appears | Yes |
| Reopen Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink` via `CommonSteps` | click-submit | URL change → waitForURL **/overview.htm** | Yes |
| Check balances | Account rows | table rows | Dynamic account numbers | EXISTING: `AccountsOverviewPage.accountTableRows` | read account numbers and Balance* cells | element appears | Dynamic rows |

## Dropdown options

| Dropdown | Visible option | Value |
|---|---|---|
| `#type` | CHECKING | `0` |
| `#type` | SAVINGS | `1` |
| `#fromAccountId` | Funding accounts in current data | Account numbers (dynamic) |
| `#fromAccountId` | Remaining funding accounts | Account numbers (dynamic) |

Both selects have no associated labels or accessible names; use their observed stable IDs. The funding account is selected by its captured account number and must have at least `$100.00` available; its options match the accounts displayed on Accounts Overview.

## Expected results

| Expect | Exact text / observed result | Java locator | Wait before reading |
|---|---|---|---|
| Heading | `Account Opened!` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Opened!"))` | element appears |
| Message | `Congratulations, your account is now open.` | `page.getByText("Congratulations, your account is now open.")` | element appears |
| New account number | `Your new account number:` followed by a dynamic linked account number | Confirmation paragraph filtered by `Your new account number:`; its link | element appears |
| New account balance | New account row has `$100.00` Balance* | `#accountTable tbody tr`, find row by remembered new account link text | element appears |
| Funding account balance | Selected funding account Balance* decreased by `$100.00` from its remembered value | `#accountTable tbody tr`, find row by remembered funding account number | element appears |

Observed help text on the form: `A minimum of $100.00 must be deposited into this account at time of opening. Please choose an existing account to transfer funds into the new account.`

Observed during exploration: first funding account `15342` had `$395.50`; account-opening confirmation named new account `21003`; the overview then showed `21003` with `$100.00`, while `15342` decreased to `$295.50`. These account numbers and balances are observations only; read them dynamically in the test.

No dialogs, frames, or popups were involved. The account opening changed data on the live test account; no rollback was performed.
