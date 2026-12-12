# Login — logout scenario

URL: `https://parabank.parasoft.com/parabank/index.htm`

Precondition: ParaBank application is open. The scenario logs in using the existing Login steps.

| Step / check | Element | Role | Accessible name | Java locator or reuse | Interaction / wait |
|---|---|---|---|---|---|
| Enter valid username and password | Username field | textbox | — | EXISTING: `LoginPage.usernameField` (`input[name='username']`) | fill; auto-wait |
| Enter valid username and password | Password field | textbox | — | EXISTING: `LoginPage.passwordField` (`input[name='password']`) | fill; auto-wait |
| Click "Log In" | Login button | button | Log In | EXISTING: `LoginPage.loginButton` (`input[value='Log In']`) | click-submit; URL changes to `**/overview.htm` |
| Click "Log Out" in Account Services | Log Out link | link | Log Out | `page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Log Out"))` | click-submit; URL changes to `/index.htm?ConnType=JDBC` and Customer Login appears |
| Customer Login panel is shown | Customer Login heading | heading | Customer Login | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Customer Login"))` | element appears |
| Customer Login panel is shown | Username field | textbox | — | EXISTING: `LoginPage.usernameField` | wait for element, then check visible |
| Customer Login panel is shown | Password field | textbox | — | EXISTING: `LoginPage.passwordField` | wait for element, then check visible |
| Customer Login panel is shown | Login button | button | Log In | EXISTING: `LoginPage.loginButton` | wait for element, then check visible |
| Account Services menu is not shown | Account Services heading | heading | Account Services | `page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Account Services"))` | absent after Customer Login appears |
| "Welcome" text is not shown | Welcome paragraph | text | begins with "Welcome" when logged in | `page.getByText("Welcome")` | absent after Customer Login appears |

Observed after login: URL `/overview.htm`; the Account Services menu contains one `Log Out` link, and a Welcome paragraph is visible.

Observed after logout: URL `/index.htm?ConnType=JDBC`; Customer Login heading, Username, Password, and Log In controls are present. The Account Services heading and Welcome paragraph are absent.

Locator ownership note: `AccountsOverviewPage` owns the shared left-menu locators, including the new logout and Account Services locators. The user approved extending the Java scope to this class. The Customer Login panel continues to reuse the existing locators in `LoginPage`.
