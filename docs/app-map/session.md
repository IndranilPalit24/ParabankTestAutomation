# Session — app map (explored 2026-12-18)

| Step | How | Observed |
|---|---|---|
| Log out | EXISTING `AccountsOverviewPage.clickLogOut()` + `waitForLogoutPage()` | back on index.htm |
| Open overview.htm directly | `Utils.navigateTo(QAURL with index.htm → overview.htm)` | HTTP 500, "Error!", "An internal error has occurred and has been logged."; Customer Login panel shown; no `#accountTable` |
| Account table | EXISTING `AccountsOverviewPage.accountTable` (`#accountTable`) | not present |
| Internal error | EXISTING `LoginPage.internalErrorMessage` via `isInternalErrorMessageShown()` | present (defect) |
