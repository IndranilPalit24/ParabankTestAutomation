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
| Read and remember Available Amount for account 28218 | Available Amount cell in row containing account 28218 | cell | Amount shown in the Available Amount column | `page.locator("table tr:has(a[href='activity.htm?id=28218']) td:last-child")` | read | element appears | Yes |
| Open account 28218 | Account link | link | 28218 | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("28218"))` | click-submit | URL change → `waitForURL **/activity.htm?id=28218` | Yes |
| Open Transfer Funds | Left-menu link | link | Transfer Funds | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Transfer Funds"))` | click-submit | URL change → `waitForURL **/transfer.htm` | Yes |
| Enter transfer amount | Amount field | textbox | Amount | `page.locator("#amount")` | fill | auto-wait | Yes |
| Select From Account | From Account dropdown | combobox | From account # | `page.locator("#fromAccountId")` | select | auto-wait | Yes |
| Select To Account | To Account dropdown | combobox | to account # | `page.locator("#toAccountId")` | select | auto-wait | Yes |
| Submit transfer | Transfer button | button | Transfer | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Transfer"))` | click-submit | element appears → Transfer Complete heading | Yes |
| Read transfer outcome | Transfer completion heading | heading | Transfer Complete! | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Transfer Complete!"))` | read | element appears | Yes |
| Read transfer confirmation | Transfer confirmation paragraph | paragraph | Dynamic transfer confirmation | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("has been transferred"))` | read | element appears | Yes |

`table tr:has(a[href='activity.htm?id=28218']) td:last-child` targets the final cell in the row identified by the observed account link; ParaBank exposes no label tying the cell to the account number.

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
- The automated run used the account after exploration had left its Available Amount at `$0.00`. The positive transfer confirmation appeared, but Available Amount remained `$0.00`, so the exact-decrease assertion failed. The negative scenario's no-success-confirmation assertion passed; it did not assert an error message because none was observed during exploration.
