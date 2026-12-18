package Pages.LoginPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.TimeoutError;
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
    private final Locator internalErrorMessage = page.getByText("An internal error has occurred and has been logged.");
    private final Locator errorHeading = page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Error!"));
    private final Locator registerLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Register"));
    private final Locator forgotLoginInfoLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Forgot login info?"));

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

    public boolean isErrorMessageVisible(){
        //Some pages (e.g. Request Loan) keep hidden error paragraphs, so count only the visible ones
        Locator.FilterOptions visibleOnly = new Locator.FilterOptions().setVisible(true);
        return errorMessage.filter(visibleOnly).count()>0
            ||internalErrorMessage.filter(visibleOnly).count()>0||errorHeading.isVisible();
    }

    public String getErrorHeading(){
        errorHeading.waitFor();
        return errorHeading.textContent().trim();
    }

    public boolean isInternalErrorMessageShown(){
        //Negative check: give the error up to 5s to render after the server response; not rendered means not shown
        try{
            //Visible only: some pages keep a hidden copy of the same error text
            internalErrorMessage.filter(new Locator.FilterOptions().setVisible(true))
                .waitFor(new Locator.WaitForOptions().setTimeout(5000));
            return true;
        }catch(TimeoutError e){
            return false;
        }
    }

    public void clickRegisterLink(){
        //Submit button: wait until visible before clicking
        registerLink.waitFor();
        registerLink.click();
    }

    public void clickForgotLoginInfoLink(){
        //Submit button: wait until visible before clicking
        forgotLoginInfoLink.waitFor();
        forgotLoginInfoLink.click();
    }

    public String getPageTitle(){
        return page.title();
    }
}
