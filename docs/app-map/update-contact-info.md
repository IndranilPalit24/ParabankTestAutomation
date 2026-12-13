# Update Contact Info

Precondition: logged in (Background: CommonSteps)

| Step | Element | Role | Accessible name | Java locator | Interaction | Wait after |
|---|---|---|---|---|---|---|
| Open Update Contact Info | Left-menu link | link | Update Contact Info | Existing: `AccountsOverviewPage.updateContactInfoLink` | click-submit | URL changes to `/updateprofile.htm` |
| Read pre-filled customer details | Profile text fields | textbox | No accessible names in saved page snapshot | `input[name='customer.firstName']`, `input[name='customer.lastName']`, `input[name='customer.address.street']`, `input[name='customer.address.city']`, `input[name='customer.address.state']`, `input[name='customer.address.zipCode']`, `input[name='customer.phoneNumber']` | read input values | fields are present |
| Change Phone # | Phone field | textbox | No accessible name in saved page snapshot | `input[name='customer.phoneNumber']` | fill | Playwright auto-waits |
| Submit profile update | Update Profile button | button | Update Profile | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Update Profile"))` | click-submit | wait for page text containing `updated` |
| Read update confirmation | Confirmation text | text | Not captured in saved evidence | text within `#rightPanel` containing `updated`; exact matching lines are captured at runtime | read and report exact text | text appears |

Saved page snapshots confirm the destination URL and show the profile fields as unnamed textboxes adjacent to their table labels. They do not retain the form's input `name` attributes, current phone value, or a successful update response. The form-field selectors use ParaBank's customer-field naming convention and require runtime verification. The success wording is deliberately not hardcoded.

The exact confirmation text is logged in the Cucumber scenario output. Personal details are not included in that log.
