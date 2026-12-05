# Transfer Funds Review

**Verdict: FAIL**

| Rule | File:line | Finding | Recommended fix |
|---|---|---|---|
| Scenario structure | `src/test/resources/features/transfer-funds.feature:18` | An action appears after an earlier `Then` at line 17, followed by another assertion. | Complete actions before the `Then` checks, or split into clearly ordered Gherkin steps. |
| Negative test banner | `src/test/java/StepDefn/TransferFundsPageStepDefn/TransferFundsPageStepDefn.java:79` | The negative over-balance step is under the positive scenario banner at line 63. | Move the negative enter-amount method under the negative banner at line 92. |
| Negative outcome wait | `src/test/java/StepDefn/TransferFundsPageStepDefn/TransferFundsPageStepDefn.java:95-101` | Transfer completion is checked immediately after submit, before an explicit result/settled-state wait. | Wait for the transfer result or another defined settled state before evaluating the outcome. |
| Observed negative behavior mismatch | `requirements/transfer-funds.md:29-30`; `src/test/resources/features/transfer-funds.feature:21-27` | The requirement and app map record that ParaBank accepted the over-available transfer, but the feature asserts rejection. | Align the assertion with the observed behavior, or explicitly retain rejection as an intentional regression check. |
