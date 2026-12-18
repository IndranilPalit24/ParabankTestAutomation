# Session

Feature file: `src/test/resources/features/session.feature` (new)
Precondition: logged in (Background)

@regression @negative @knownDefect @TC30 @testng8 — Open an account page after logging out
1. Click "Log Out" in Account Services
2. Open the Accounts Overview URL directly (QAURL with index.htm replaced by overview.htm)
Expect: no account table is shown, and no internal error page
KNOWN DEFECT (observed 2026-12-18): HTTP 500, heading "Error!", "An internal error has occurred and has been logged."
(The Customer Login panel is shown and no account data leaks — only the error page is wrong.)
