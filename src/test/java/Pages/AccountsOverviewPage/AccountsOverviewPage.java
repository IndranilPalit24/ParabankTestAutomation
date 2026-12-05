package Pages.AccountsOverviewPage;

import DriverManager.PlaywrightManager;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class AccountsOverviewPage {
    private final Page page = PlaywrightManager.getPage();
    private final Locator accountsOverviewLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Accounts Overview"));
    private final Locator sourceAccountLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("28218"));
    private final Locator transferFundsLink = page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Transfer Funds"));
    private final Locator sourceAccountAvailableAmount = page.locator("table tr:has(a[href='activity.htm?id=28218']) td:last-child");

    public void clickAccountsOverviewLink(){
        //Submit button: wait until visible before clicking
        accountsOverviewLink.waitFor();
        accountsOverviewLink.click();
    }

    public void waitForAccountsOverviewPage(){
        page.waitForURL("**/overview.htm");
    }

    public String getSourceAvailableAmount(){
        sourceAccountAvailableAmount.waitFor();
        return sourceAccountAvailableAmount.textContent().trim();
    }

    public void clickSourceAccount(){
        //Submit button: wait until visible before clicking
        sourceAccountLink.waitFor();
        sourceAccountLink.click();
    }

    public void waitForAccountActivityPage(){
        page.waitForURL("**/activity.htm*");
    }

    public void clickTransferFundsLink(){
        //Submit button: wait until visible before clicking
        transferFundsLink.waitFor();
        transferFundsLink.click();
    }

    public void waitForTransferFundsPage(){
        page.waitForURL("**/transfer.htm");
    }
}
