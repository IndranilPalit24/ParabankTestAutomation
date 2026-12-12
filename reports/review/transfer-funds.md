| Rule | File:line | PASS/FAIL | Fix |
|---|---|---|---|
| Code style | `src/test/java/StepDefn/TransferFundsPageStepDefn/TransferFundsPageStepDefn.java`; `src/test/java/Pages/TransferFundsPage/TransferFundsPage.java`; `src/test/java/Pages/AccountsOverviewPage/AccountsOverviewPage.java` | PASS | None |
| Feature | `src/test/resources/features/transfer-funds.feature:17-18` | FAIL | Move the Accounts Overview action before the transfer-confirmation `Then`, then keep all checks after the actions. |
| Steps | `src/test/java/StepDefn/TransferFundsPageStepDefn/TransferFundsPageStepDefn.java:79-92` | FAIL | Move the over-available enter-amount method under the negative scenario banner. |
| Page | `src/test/java/Pages/TransferFundsPage/TransferFundsPage.java:12-17`; `src/test/java/Pages/AccountsOverviewPage/AccountsOverviewPage.java:13` | FAIL | Add the required one-line reason comments for locators below options 1-3. |
| Waits | `src/test/java/StepDefn/TransferFundsPageStepDefn/TransferFundsPageStepDefn.java:95-101` | FAIL | Wait for a settled transfer/result state before checking whether the negative transfer completed. |
| Interactions | `src/test/java/Pages/TransferFundsPage/TransferFundsPage.java:23-29` | PASS | None |
| Forbidden classes | Transfer-funds step/page/runner files | PASS | None |
| Runner | `src/test/java/Runners/TransferFundsPageRunner/TransferFundsPageRunner.java:6-10`; `testng.xml:8-13` | PASS | None |
| Requirement alignment | `src/test/resources/features/transfer-funds.feature:21-31`; `requirements/transfer-funds.md`; `docs/app-map/transfer-funds.md` | FAIL | Align the negative scenario with the documented observed behavior: ParaBank accepts the over-available transfer. |
VERDICT: FAIL
