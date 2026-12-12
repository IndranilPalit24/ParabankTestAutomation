# Request Loan

Feature file: `src/test/resources/features/request-loan.feature` (existing; add these scenarios only, preserve existing scenario)
Page: Request Loan (left menu, after login)
Precondition: logged in (Background: CommonSteps)
Data: low-funds scenario loan amount 100000; down payment 10; first account in dropdown. Empty-fields scenario leaves both amount fields blank.

Preserve the existing scenario unchanged:

@smoke @positive
Scenario: Loan request is approved
1. Click "Request Loan" in Account Services
2. Enter loan amount 100
3. Enter down payment 10
4. Select the from account
5. Click "Apply Now"
Expect: heading "Loan Request Processed"
Expect: Loan Provider "Wealth Securities Dynamic Loans (WSDL)"
Expect: Status "Approved"
Expect: message "Congratulations, your loan has been approved."
Expect: "Your new account number:" followed by the new loan account number
6. Open Accounts Overview
Expect: the new loan account is listed

@sanity @negative
Scenario: Loan request is denied when funds are too low
1. Click "Request Loan" in Account Services
2. Enter loan amount 100000
3. Enter down payment 10
4. Select the first account
5. Click "Apply Now"
Expect: heading "Loan Request Processed"
Expect: Loan Provider "Wealth Securities Dynamic Loans (WSDL)"
Expect: Status "Denied"
Expect: message "We cannot grant a loan in that amount with your available funds."

@regression @negative @knownDefect
Scenario: Loan request with empty fields
1. Click "Request Loan" in Account Services
2. Leave Loan Amount and Down Payment empty
3. Click "Apply Now"
Expected behavior: validation messages for Loan Amount and Down Payment, and no loan is processed
Known defect: Exploration showed "Error!" and "An internal error has occurred and has been logged."; no field-specific validation messages or loan result appeared. Assert the expected validation behavior and report the actual observed behavior.

The empty-fields scenario checks each existing input's browser-native validation feedback independently. The observed Error heading and message are captured as the actual outcome and included in failures of the expected validation assertions.
