# Forgot Login Info — app map (explored 2026-12-18, logged out)

URL: `lookup.htm` (wait `**/lookup.htm*`)

| Element | Java locator | Interaction | Wait after |
|---|---|---|---|
| "Forgot login info?" link (owned by LoginPage) | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Forgot login info?"))` | click-submit | waitForURL |
| Find My Login Info button | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Find My Login Info"))` | click-submit | errors appear |
| Field errors | `page.locator("#rightPanel span.error")` | read list | first error appears |
