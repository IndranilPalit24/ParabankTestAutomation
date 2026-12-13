# Account Services Navigation

Precondition: logged in (Background: CommonSteps)

| Link | Role | Accessible name | Java locator or existing | Destination | Wait after |
|---|---|---|---|---|---|
| Open New Account | link | Open New Account | Existing: `AccountsOverviewPage.openNewAccountLink` | `/openaccount.htm` | URL changes; wait for page heading |
| Accounts Overview | link | Accounts Overview | Existing: `AccountsOverviewPage.accountsOverviewLink` | `/overview.htm` | URL remains `/overview.htm`; wait for page heading |
| Transfer Funds | link | Transfer Funds | Existing: `AccountsOverviewPage.transferFundsLink` | `/transfer.htm` | URL changes; wait for page heading |
| Bill Pay | link | Bill Pay | Existing: `AccountsOverviewPage.billPayLink` | `/billpay.htm` | URL changes; wait for page heading |
| Find Transactions | link | Find Transactions | Existing: `AccountsOverviewPage.findTransactionsLink` | `/findtrans.htm` | URL changes; wait for page heading |
| Update Contact Info | link | Update Contact Info | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Update Contact Info"))` | `/updateprofile.htm` | URL changes; wait for page heading |
| Request Loan | link | Request Loan | Existing: `AccountsOverviewPage.requestLoanLink` | `/requestloan.htm` | URL changes; wait for page heading |

The Update Contact Info destination heading is recorded as `Update Profile` using the user's approval; it was not confirmed by a live browser during this exploration. The saved browser snapshot confirms the link target `/updateprofile.htm`. The Request Loan heading `Apply for a Loan` is confirmed by the saved snapshot.

Destination headings are read by accessible heading role and compared with the scenario's expected text. The error check reuses `LoginPage`'s `#rightPanel .error` locator and also checks the observed generic error heading `Error!` and message `An internal error has occurred and has been logged.`.
