# Update Contact Info

Feature file: `src/test/resources/features/update-contact-info.feature` (new)
Page: Update Contact Info, left menu after login
Precondition: logged in (Background: CommonSteps)

@sanity @positive @TC13 @testng5
Scenario: Update the phone number
1. Click "Update Contact Info" in Account Services
2. Verify the form is pre-filled with the customer's current details
3. Remember the current phone number
4. Change Phone # to "8888888888"
5. Click "Update Profile"
6. Capture and report the exact profile-update confirmation text
7. Open "Update Contact Info" again
8. Verify Phone # shows "8888888888"
9. Restore the remembered phone number and submit the update
10. Reopen the form and verify the original phone number was restored

The confirmation text is captured from the page at runtime and reported in the Cucumber scenario output; its wording is not hardcoded.
