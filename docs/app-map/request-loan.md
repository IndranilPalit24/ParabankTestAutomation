# Request Loan

URL: `https://parabank.parasoft.com/parabank/requestloan.htm`

Precondition: logged in (Background: CommonSteps)

| Step | Element | Role | Accessible name | Java locator or EXISTING | Interaction | Wait after | Unique |
|---|---|---|---|---|---|---|---|
| Click "Request Loan" in Account Services | Left-menu link | link | Request Loan | Shared menu element; add to `AccountsOverviewPage` (not to the feature page) | click-submit | URL change → waitForURL **/requestloan.htm** | Yes |
| Enter loan amount | Loan amount input | textbox | No accessible name | `page.locator("#amount")` | fill | auto-wait | Yes |
| Enter down payment | Down payment input | textbox | No accessible name | `page.locator("#downPayment")` | fill | auto-wait | Yes |
| Select the from account | From-account dropdown | combobox | No accessible name | `page.locator("#fromAccountId")` | select | auto-wait | Yes |
| Click "Apply Now" | Loan submission button | button | Apply Now | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply Now"))` | click-submit | element appears → Loan Request Processed heading | Yes |
| Read approval details | Loan result table | table | — | `page.locator("#rightPanel table")` | read | element appears | Yes |
| Read approval message | Approval text | text | Congratulations, your loan has been approved. | `page.getByText("Congratulations, your loan has been approved.")` | read | element appears | Yes |
| Read new account number | New account link | link | Dynamic account number | `page.locator("#rightPanel p").filter(new Locator.FilterOptions().setHasText("Your new account number:")).getByRole(AriaRole.LINK)` | read link text | element appears | Yes |
| Read denial message | Denial text | text | We cannot grant a loan in that amount with your available funds. | `page.getByText("We cannot grant a loan in that amount with your available funds.")` | read | element appears |
| Submit empty loan fields | Apply Now button | button | Apply Now | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Apply Now"))` | click-submit | element appears → Error heading | Yes |
| Read empty-fields error | Error message | text | An internal error has occurred and has been logged. | `page.getByText("An internal error has occurred and has been logged.")` | read | element appears |
| Check Loan Amount validation feedback | Loan amount input's native validation message | textbox | No accessible name | Existing `page.locator("#amount")`; read its browser-native `validationMessage` property | read | element is present |
| Check Down Payment validation feedback | Down payment input's native validation message | textbox | No accessible name | Existing `page.locator("#downPayment")`; read its browser-native `validationMessage` property | read | element is present |
| Check no loan result was processed | Loan Request Processed heading | heading | Loan Request Processed | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Loan Request Processed"))` | visibility state | Error result was waited for first |
| Open Accounts Overview | Left-menu link | link | Accounts Overview | EXISTING: `AccountsOverviewPage.accountsOverviewLink` via `CommonSteps` | click-submit | URL change → waitForURL **/overview.htm** | Yes |
| Verify new loan account is listed | Account table rows | row | Dynamic account number | EXISTING: `AccountsOverviewPage.accountTableRows` (`#accountTable tbody tr`) | read account numbers | element appears | Dynamic rows |

## Dropdown options

| Dropdown | Visible option | Value |
|---|---|---|
| `#fromAccountId` | First option in the initial approved-loan exploration | `21003` |
| `#fromAccountId` | Remaining options in the initial approved-loan exploration | `15564`, `15897`, `15342` |
| `#fromAccountId` | Options in the latest low-funds exploration | `13788`, `14121` |

The dropdown has no associated label or accessible name. Its stable ID is `fromAccountId`. Option order and values are dynamic. The first Accounts Overview row in the latest exploration was `13788`, matching the first dropdown option; the test must select the first option dynamically.

## Expected results

| Expect | Exact text / observed result | Java locator | Wait before reading |
|---|---|---|---|
| Heading | `Loan Request Processed` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Loan Request Processed"))` | element appears |
| Loan Provider | `Wealth Securities Dynamic Loans (WSDL)` | `page.locator("#rightPanel table")`, provider row | element appears |
| Status | `Approved` | `page.locator("#rightPanel table")`, status row | element appears |
| Approval message | `Congratulations, your loan has been approved.` | `page.getByText("Congratulations, your loan has been approved.")` | element appears |
| New account number | `Your new account number:` followed by linked account `22779` | Confirmation paragraph filtered by `Your new account number:`; its link | element appears |
| New loan account is listed | Accounts Overview contained a row for `22779` | `page.locator("#accountTable tbody tr")`, find row by captured account number | element appears |
| Low-funds denial heading | `Loan Request Processed` | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Loan Request Processed"))` | element appears |
| Low-funds denial provider | `Wealth Securities Dynamic Loans (WSDL)` | `page.locator("#rightPanel table")`, Provider row | element appears |
| Low-funds denial status | `Denied` in the Status row | `page.locator("#rightPanel table")`, Status row | element appears |
| Low-funds denial message | `We cannot grant a loan in that amount with your available funds.` | `page.getByText("We cannot grant a loan in that amount with your available funds.")` | element appears |
| Loan Amount validation feedback | A non-empty browser-native `validationMessage` from the existing `#amount` input | Existing `page.locator("#amount")`; read its `validationMessage` property | element is present |
| Down Payment validation feedback | A non-empty browser-native `validationMessage` from the existing `#downPayment` input | Existing `page.locator("#downPayment")`; read its `validationMessage` property | element is present |
| No loan was processed for empty fields | `Loan Request Processed` heading is not visible after the Error result | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Loan Request Processed"))` | wait for empty-fields error first |
| Empty fields actual result | Observed `Error!` heading and `An internal error has occurred and has been logged.`; no field-specific validation messages or loan result appeared | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Error!"))`; `page.getByText("An internal error has occurred and has been logged.")` | element appears |

Observed result from submitting loan amount `$100` and down payment `$10` from the first dropdown option: heading `Loan Request Processed`; provider `Wealth Securities Dynamic Loans (WSDL)`; status `Approved`; message `Congratulations, your loan has been approved.`; new account link `22779`. The Accounts Overview then listed `22779` with `$100.00`.

## Additional scenarios explored

### Loan request denied for insufficient funds

Submitted loan amount `$100000`, down payment `$10`, using the first option in the funding account dropdown. Observed heading `Loan Request Processed`, provider `Wealth Securities Dynamic Loans (WSDL)`, date `12-12-2026`, status `Denied`, and exact message `We cannot grant a loan in that amount with your available funds.` No new account number link appeared. The denied result is captured separately from the approved message and new-account link.

### Empty loan request

Submitted the form with both Loan Amount and Down Payment blank. ParaBank navigated to an error result with heading `Error!` and exact message `An internal error has occurred and has been logged.` No field-specific validation messages appeared and no loan result was processed. The known-defect scenario records this actual outcome, checks for browser-native validation feedback independently on each existing input, and reports the observed Error heading/message in each failed validation assertion.

No dialogs, frames, or popups were involved. The approved loan exploration changed live account data by creating loan account `22779`; the denied and empty submissions did not create an account. Account numbers are observations only and must be captured dynamically in tests.
