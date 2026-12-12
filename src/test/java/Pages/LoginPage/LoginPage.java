package Pages.LoginPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class LoginPage {
    private final Page page = PlaywrightManager.getPage();
    //No label on ParaBank login inputs, using name attribute
    private final Locator usernameField = page.locator("input[name='username']");
    private final Locator passwordField = page.locator("input[name='password']");
    private final Locator loginButton = page.locator("input[value='Log In']");
    private final Locator customerLoginHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Customer Login"));
    //Error text has no role or label, using CSS scoped to the right panel
    private final Locator errorMessage = page.locator("#rightPanel .error");

    public void enterUsername(String username){
        usernameField.fill(username);
    }

    public void enterPassword(String password){
        passwordField.fill(password);
    }

    public void clickLogin(){
        //Submit button: wait until visible before clicking
        loginButton.waitFor();
        loginButton.click();
    }

    public void loginAs(String username, String password){
        enterUsername(username);
        enterPassword(password);
        clickLogin();
    }

    public void waitForAccountsOverviewPage(){
        page.waitForURL("**/overview.htm");
    }

    public void waitForCustomerLoginPage(){
        page.waitForURL("**/index.htm*");
        customerLoginHeading.waitFor();
    }

    public boolean isCustomerLoginPanelShown(){
        customerLoginHeading.waitFor();
        usernameField.waitFor();
        passwordField.waitFor();
        loginButton.waitFor();
        return customerLoginHeading.isVisible()&&usernameField.isVisible()
            &&passwordField.isVisible()&&loginButton.isVisible();
    }

    public String getErrorMessage(){
        errorMessage.waitFor();
        return errorMessage.textContent().trim();
    }

    public String getPageTitle(){
        return page.title();
    }
}
