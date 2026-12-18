# Contact Us — app map (explored 2026-12-18, logged out)

URL: `contact.htm` (wait `**/contact.htm*`)

| Element | Java locator | Interaction | Wait after |
|---|---|---|---|
| Header "contact" link (owned by NavigationPage; exact name because footer "Contact Us" also matches) | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("contact").setExact(true))` | click-submit | waitForURL |
| Send to Customer Care button | `page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send to Customer Care"))` | click-submit | errors appear |
| Field errors | `page.locator("#rightPanel span.error")` | read list | first error appears |
