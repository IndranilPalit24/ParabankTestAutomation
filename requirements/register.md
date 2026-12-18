# Register

Feature file: `src/test/resources/features/register.feature` (new)
Page: Register (`register.htm`), opened from the "Register" link in the left Customer Login panel
Precondition: ParaBank is open, user is logged OUT (no login Background)
Data: First "Test", Last "User", Address "1 Test Street", City "Pune", State "MH", Zip "411001", SSN "123-45-6789";
username = "user" + timestamp; fake passwords only ("Test@123", "Dummy123", "Different456")

@sanity @positive @TC14 @testng9 — Register a new user
Expect: heading "Welcome <username>" and "Your account was created successfully. You are now logged in."

@regression @negative @TC17 @testng9 — Register with all fields empty
Expect, in order: "First name is required.", "Last name is required.", "Address is required.", "City is required.",
"State is required.", "Zip Code is required.", "Social Security Number is required.", "Username is required.",
"Password is required.", "Password confirmation is required." No message for Phone #.

@regression @negative @TC18 @testng9 — Passwords do not match
Expect: "Passwords did not match."

@regression @negative @TC19 @testng9 — Username already exists
Precondition: a throwaway user is registered first and logged out (never uses the config.properties user,
so a demo-database reset can never create that account with a dummy password)
Expect: "This username already exists."
