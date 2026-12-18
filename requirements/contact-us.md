# Contact Us

Feature file: `src/test/resources/features/contact-us.feature` (new)
Page: Customer Care (`contact.htm`), opened from the "contact" link in the header
Precondition: logged OUT

@regression @negative @TC21 @testng10 — Customer care form with all fields empty
Expect, in order: "Name is required.", "Email is required.", "Phone is required.", "Message is required."
