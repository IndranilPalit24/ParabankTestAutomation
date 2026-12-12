# Bill Pay

URL: `https://parabank.parasoft.com/parabank/billpay.htm`

Precondition: logged in (Background: CommonSteps)

| Step | Element | Role | Accessible name | Java locator | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Open Bill Pay | Left-menu link | link | Bill Pay | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Bill Pay"))` (owned by shared `AccountsOverviewPage`) | click-submit | URL change → waitForURL **/billpay.htm** | Yes |
| Enter payee name | Payee name field | textbox | No accessible name | `page.locator("input[name='payee.name']")` | fill | auto-wait | Yes |
| Enter street address | Address field | textbox | No accessible name | `page.locator("input[name='payee.address.street']")` | fill | auto-wait | Yes |
| Enter city | City field | textbox | No accessible name | `page.locator("input[name='payee.address.city']")` | fill | auto-wait | Yes |
| Enter state | State field | textbox | No accessible name | `page.locator("input[name='payee.address.state']")` | fill | auto-wait | Yes |
| Enter zip code | Zip Code field | textbox | No accessible name | `page.locator("input[name='payee.address.zipCode']")` | fill | auto-wait | Yes |
| Enter phone | Phone field | textbox | No accessible name | `page.locator("input[name='payee.phoneNumber']")` | fill | auto-wait | Yes |
| Enter account number | Account # field | textbox | No accessible name | `page.locator("input[name='payee.accountNumber']")` | fill | auto-wait | Yes |
| Verify account number | Verify Account # field | textbox | No accessible name | `page.locator("input[name='verifyAccount']")` | fill | auto-wait | Yes |
| Enter amount | Amount field | textbox | No accessible name | `page.locator("input[name='amount']")` | fill | auto-wait | Yes |
| Select from account | From account dropdown | combobox | Dynamic account number | `page.locator("select[name='fromAccountId']")` | select the remembered account with at least `$5.00` available | auto-wait | Yes |
| Submit bill payment | Send Payment button | button | Send Payment | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send Payment"))` | click-submit | Element appears → Bill Payment Complete heading | Yes |
| Read payment result | Result heading | heading | Bill Payment Complete | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Bill Payment Complete"))` | read | element appears | Yes |
| Read payment result | Confirmation paragraph | paragraph | Dynamic confirmation | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Bill Payment to"))` | read | element appears | Yes |
| Return to Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink`, via `CommonSteps` | click-submit | URL change → waitForURL **/overview.htm** | Yes |
| Check from-account balance | Account row | table row/cell | Dynamic account number | EXISTING: `AccountsOverviewPage.accountTableRows` (`#accountTable tbody tr`) | read Balance* by remembered account number | element appears | Dynamic rows |

Fields have visible adjacent row labels but no associated `<label>` and no accessible field names. Use their stable `name` attributes, not the phone field's observed generated id. No dropdown label is associated with the From account select.

## From-account dropdown options

The dropdown's observed order and labels/values were: `15897`, `21003`, `15342`, `15564` (all dynamic account numbers). Account numbers and dropdown order are dynamic.

Select the first Accounts Overview row with at least `$5.00` available and use its captured account number; do not rely on the dropdown's first option because its order can differ from the overview.

## Exact observed messages/results

| Result | Exact text / values | Locator | Wait before reading |
|---|---|---|---|
| Form heading | `Bill Payment Service` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Bill Payment Service"))` | element appears |
| Form help text | `Enter payee information` | `page.getByText("Enter payee information")` | element appears |
| Successful payment heading | `Bill Payment Complete` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Bill Payment Complete"))` | element appears |
| Bill payment confirmation | `Bill Payment to Electric Co in the amount of $5.00 from account 15342 was successful.` (observed example; use the captured first Accounts Overview account id) | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Bill Payment to"))` | element appears |
| Additional success text | `See Account Activity for more details.` | `page.getByText("See Account Activity for more details.")` | element appears |
| From-account balance, first dropdown option exploration | Before: `15897` had `$100.00`; after: `$95.00` | EXISTING `#accountTable tbody tr` row matching account number | element appears |
| From-account balance, clarified first overview row | Before: `15342` had `$285.50`; after: `$280.50` | EXISTING `#accountTable tbody tr` row matching account number | element appears |

Exact confirmation using the clarified first Accounts Overview row: `Bill Payment to Electric Co in the amount of $5.00 from account 15342 was successful.`

Two exploration payments were submitted: one using the dropdown's initial first option (`15897`) before clarifying the meaning of “first account”, and one using the clarified first Accounts Overview row (`15342`). Each changed the live test user's balance by `$5.00`; no rollback was performed. No dialog, frame, or popup was observed; browser console showed no errors.
