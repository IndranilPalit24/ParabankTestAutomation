# Login

Feature file: `src/test/resources/features/login.feature` (existing; add this scenario only)
Page: Home page, then Accounts Overview
Precondition: ParaBank application is open; this scenario performs the login using the existing steps.
Data: valid username and password from `config.properties`

@smoke @positive
Scenario: Log out ends the session
1. Enter valid username and password
2. Click "Log In"
3. Click "Log Out" in Account Services
Expect: the Customer Login panel (Username, Password, Log In) is shown
Expect: the Account Services menu and the "Welcome" text are not shown
