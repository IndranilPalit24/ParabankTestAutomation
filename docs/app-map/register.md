# Register — app map (explored 2026-12-18, logged out)

URL: `register.htm` (the left-panel link adds `;jsessionid=...`, so wait with `**/register.htm*`)

| Element | Java locator | Interaction | Wait after |
|---|---|---|---|
| Register link (left Customer Login panel, owned by LoginPage) | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Register"))` | click-submit | waitForURL `**/register.htm*` |
| First Name … SSN, Username, Password | `page.locator("[id='customer.firstName']")` etc. (no label element, ids contain dots) | fill | auto-wait |
| Confirm | `page.locator("#repeatedPassword")` | fill | auto-wait |
| Register button | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Register"))` | click-submit | page reloads; read the result element |
| Welcome heading | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Welcome"))` | read | element appears |
| Account created text | `page.getByText("Your account was created successfully. You are now logged in.")` | read | element appears |
| All field errors | `page.locator("#rightPanel span.error")` | read list | first error appears |
| Phone error (must not exist) | `page.locator("[id='customer.phoneNumber.errors']")` | isVisible | none |
| Confirm error | `page.locator("[id='repeatedPassword.errors']")` → "Passwords did not match." | read | element appears |
| Username error | `page.locator("[id='customer.username.errors']")` → "This username already exists." | read | element appears |
