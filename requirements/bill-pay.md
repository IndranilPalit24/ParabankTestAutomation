# Bill Pay

Feature file: `src/test/resources/features/bill-pay.feature` (new)
Page: Bill Pay (left menu, after login)
Precondition: logged in (Background: CommonSteps)
Data: Payee "Electric Co", Address "1 Power Street", City "Pune", State "MH", Zip "411001", Phone "9999999999", Account # "12345", Verify Account # "12345", Amount 5, from = first account with at least $5.00 available shown on Accounts Overview

@smoke @positive
Scenario: Pay a bill to a valid payee
1. Open Accounts Overview and remember the balance of the from account
2. Click "Bill Pay" in Account Services
3. Enter payee name, address, city, state, zip code and phone from Data
4. Enter account number 12345 and verify account number 12345
5. Enter amount 5
6. Select the from account
7. Click "Send Payment"
Expect: bill payment confirmation naming payee "Electric Co", amount $5.00 and the from account
8. Open Accounts Overview
Expect: from account balance decreased by exactly 5.00

@regression @negative @TC25 @testng10 — Bill pay with all fields empty
Expect, in order: "Payee name is required.", "Address is required.", "City is required.", "State is required.",
"Zip Code is required.", "Phone number is required.", "Account number is required." (Account #),
"Account number is required." (Verify Account #), "The amount cannot be empty."

@regression @negative @TC26 @testng11 — Account numbers do not match (12345 / 54321)
Expect: "The account numbers do not match." and no Bill Payment Complete
