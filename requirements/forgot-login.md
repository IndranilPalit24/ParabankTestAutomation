# Forgot Login Info

Feature file: `src/test/resources/features/forgot-login.feature` (new)
Page: Customer Lookup (`lookup.htm`), opened from "Forgot login info?" in the left Customer Login panel
Precondition: logged OUT

@regression @negative @TC20 @testng10 — Customer lookup with all fields empty
Expect, in order: "First name is required.", "Last name is required.", "Address is required.", "City is required.",
"State is required.", "Zip Code is required.", "Social Security Number is required."
