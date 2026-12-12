# Accounts Overview

URL: `https://parabank.parasoft.com/parabank/overview.htm`

Precondition: logged in (Background: CommonSteps)

| Step | Element | Role | Accessible name | Java locator or EXISTING | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Click "Accounts Overview" in Account Services | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink` | click-submit | Element appears → Accounts Overview heading/table; URL remained `/overview.htm` | Yes |
| Check heading | Page heading | heading | Accounts Overview | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Accounts Overview"))` | read | element appears | Yes |
| Check table columns | Account table | table | — | `page.locator("#accountTable")` | read | element appears | Yes |
| Check table columns | Account column header | columnheader | Account | `page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Account"))` | read | element appears | Yes |
| Check table columns | Balance column header | columnheader | Balance* | `page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Balance*"))` | read | element appears | Yes |
| Check table columns | Available Amount column header | columnheader | Available Amount | `page.getByRole(AriaRole.COLUMNHEADER, new Page.GetByRoleOptions().setName("Available Amount"))` | read | element appears | Yes |
| Check amount format and total | Account data rows and Total row | row | Dynamic account / Total | `page.locator("#accountTable tbody tr")` | read all row cells | element appears | Four rows observed |
| Check note under table | Footnote | text | `*Balance includes deposits that may be subject to holds` | `page.getByText("*Balance includes deposits that may be subject to holds")` | read | element appears | Yes |

## Expected results

| Expect | Exact text / observed result | Java locator | Wait before reading |
|---|---|---|---|
| Heading | `Accounts Overview` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Accounts Overview"))` | element appears |
| Table columns | `Account`, `Balance*`, `Available Amount` | `page.locator("#accountTable")` and its column headers | element appears |
| Every amount uses `$0.00` format | All nonempty monetary cells in account rows and Total row | `page.locator("#accountTable tbody tr")`, read each row's cells | element appears |
| Total equals sum of account balances | Account balances `$395.50 + $110.00 + $100.00 = $605.50`; displayed Total `$605.50` | `page.locator("#accountTable tbody tr")`, read each row's cells | element appears |
| Note under the table | `*Balance includes deposits that may be subject to holds` | `page.getByText("*Balance includes deposits that may be subject to holds")` | element appears |

Observed account rows: `15342 | $395.50 | $395.50`; `15564 | $110.00 | $110.00`; `15897 | $100.00 | $100.00`; `Total | $605.50 |` (Available Amount is blank on the Total row).

Notes:
- The Accounts Overview link was already the current route after login. Clicking it kept the URL at `/overview.htm`; the heading and table remained visible.
- The table has the stable id `accountTable`; it is the only matching table. Each of the three named column headers appears exactly once.
- Account numbers and balances vary by test data. Assertions should read all displayed rows at runtime, validate each nonempty amount against `$0.00` formatting, and calculate the total from the account balance cells rather than hardcoding these observed values.
- No dropdowns, dialogs, frames, or popups are involved.
