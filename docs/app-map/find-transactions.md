# Find Transactions

URL: `https://parabank.parasoft.com/parabank/findtrans.htm`

Precondition: logged in (Background: CommonSteps)

The positive scenario reuses the dynamic transfer steps from `TransferFundsPageStepDefn`: `User opens Accounts Overview from left menu`, `User remembers the first two account numbers and Balance* amounts`, `User opens Transfer Funds from left menu`, `User enters amount 10`, `User selects the remembered first account as From Account`, `User selects the remembered second account as To Account`, and `User clicks Transfer`.

| Step | Element | Role | Accessible name | Java locator or EXISTING | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Open Find Transactions | Left-menu link | link | Find Transactions | Shared menu link; add to `AccountsOverviewPage` | click-submit | URL change → waitForURL **/findtrans.htm** | Yes |
| Select account | Account dropdown | combobox | No accessible name | `page.locator("#accountId")` | select | auto-wait | Yes |
| Enter transaction ID | Transaction ID field | textbox | No accessible name | `page.locator("#transactionId")` | fill (empty for negative case) | auto-wait | Yes |
| Submit transaction ID search | Find Transactions button | button | Find Transactions (repeated) | `page.locator("#findById")` | click-submit | element appears → inline error | Yes |
| Read transaction ID error | Inline error | text | — | `page.locator("#transactionIdError")` | read | element appears | Yes |
| Enter date | Date field | textbox | No accessible name | `page.locator("#transactionDate")` | fill | auto-wait | Yes |
| Submit date search | Find Transactions button | button | Find Transactions (repeated) | `page.locator("#findByDate")` | click-submit | element appears → inline error | Yes |
| Read date error | Inline error | text | — | `page.locator("#transactionDateError")` | read | element appears | Yes |
| Enter amount | Amount field | textbox | No accessible name | `page.locator("#amount")` | fill | auto-wait | Yes |
| Submit amount search | Find Transactions button | button | Find Transactions (repeated) | `page.locator("#findByAmount")` | click-submit | element appears → Transaction Results heading/table | Yes |
| Read transaction results heading | Page heading | heading | Transaction Results | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transaction Results"))` | read | element appears | Yes |
| Read transaction results | Results table | table | — | `page.locator("#transactionTable")` | read rows/cells | element appears | Yes |

The form labels and buttons are not exposed as accessible names; the four identical Find Transactions buttons have stable IDs `findById`, `findByDate`, `findByDateRange`, and `findByAmount`. Use these IDs to target the intended search action. The account selector has a stable ID; its options are dynamic account numbers.

## Dropdown options

| Dropdown | Visible option | Value |
|---|---|---|
| `#accountId` | Accounts shown for this customer | Dynamic account number as label and value |

During exploration, `#accountId` offered `13788` and `14121`, with `13788` selected by default. The positive test selects the remembered transfer source account explicitly, because the dropdown order can differ from Accounts Overview.

## Expected results

| Expect | Exact text / observed result | Java locator | Wait before reading |
|---|---|---|---|
| Amount search heading | `Transaction Results` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transaction Results"))` | element appears |
| Amount search row | Exactly one row: date `12-12-2026`, transaction `Funds Transfer Sent`, Debit `$10.00`, Credit blank | `page.locator("#transactionTable tbody tr")` | element appears |
| Empty transaction ID validation | `Invalid transaction ID` beside the transaction ID input | `page.locator("#transactionIdError")` | element appears |
| Invalid date validation | `Invalid date format` beside the date input | `page.locator("#transactionDateError")` | element appears |

## Notes

- The Find Transactions page URL remained `/findtrans.htm` after searches. Successful search replaces the search form with the results heading/table; validation errors remain inline next to their fields without changing the URL.
- Supported date input format displayed beside the field is `MM-DD-YYYY`.
- Search result transaction date matched the current exploration date (`12-12-2026`); the test should compare to today's date dynamically in the displayed format.
- The page displayed `An internal error has occurred and has been logged.` separately from the form/results during exploration. The amount search still returned the expected result, and the negative validations showed their field-specific messages.
- Exploration transferred `$10.00` from the dynamically selected first account `13788` to the second account `14121`; the exact transfer confirmation was `$10.00 has been transferred from account #13788 to account #14121.` These IDs are observations only and must not be hardcoded.
- No dialogs, frames, or popups were involved.
